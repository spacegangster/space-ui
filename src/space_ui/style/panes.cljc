(ns space-ui.style.panes
  "The material of a UIv4 pane, and which one a page's gradient asks for.
   A pane is translucent, so what its text stands on is the pane over the
   gradient: the side and the opacity are both the gradient's to decide.
   The colours are in space-ui.style.color-core. Where a pane-style is asked for, it is
   a key of cc/pane-styles, or such a map itself, as the dev card Light tries them out."
  (:require [space-ui.style.color-core :as cc]))


(def min-alpha cc/min-pane-alpha)
(def ^:private max-alpha 0.9)
(def ^:private alpha-step 0.05)

(def min-contrast "WCAG AA for body text, 4.5, and a little for the ink's own 0.99" 4.6)

(def ^:private min-contrast--lit "WCAG AA" 4.5)

(defn- get-style [pane-style]
  (if (map? pane-style) pane-style (cc/pane-styles pane-style)))

(defn mode->pane-style
  "A gradient's :lod / :dol (common.const.gradients) as the pane it means."
  [mode]
  (if (= :dol mode)
    :pane-style/dark-on-light
    :pane-style/light-on-dark))


(defn- hsl->rgb
  "[r g b], each from 0 to 1"
  [{:keys [h s l]}]
  (let [s         (/ s 100)
        l         (/ l 100)
        amplitude (* s (min l (- 1 l)))]
    (mapv (fn [n]
            (let [k (mod (+ n (/ h 30)) 12)]
              (- l (* amplitude (max -1 (min (- k 3) (- 9 k) 1))))))
          [0 8 4])))

(defn- lay-over [top alpha bottom]
  (mapv #(+ (* alpha %1) (* (- 1 alpha) %2)) top bottom))

(defn- calc-luminance [rgb]
  (reduce + (map (fn [weight v]
                   (* weight (if (<= v 0.03928)
                               (/ v 12.92)
                               (Math/pow (/ (+ v 0.055) 1.055) 2.4))))
                 [0.2126 0.7152 0.0722] rgb)))

(defn- calc-contrast--rgb [a b]
  (let [la (calc-luminance a)
        lb (calc-luminance b)]
    (/ (+ (max la lb) 0.05)
       (+ (min la lb) 0.05))))

(defn calc-contrast
  "WCAG contrast of two opaque colours, 1 to 21"
  [hsl-a hsl-b]
  (calc-contrast--rgb (hsl->rgb hsl-a) (hsl->rgb hsl-b)))

(defn calc-ink-contrast
  "Contrast of the ink where it reads worst along the gradient, with the fill laid over it"
  [ink fill alpha gradient-colors]
  (let [fill (hsl->rgb fill)
        ink  (hsl->rgb ink)]
    (->> gradient-colors
         (map #(calc-contrast--rgb ink (lay-over fill alpha (hsl->rgb %))))
         (reduce min 21))))

(defn calc-text-contrast
  "Contrast of a pane's text where it reads worst along the gradient"
  [pane-style alpha gradient-colors]
  (let [{:pane/keys [fill ink]} (get-style pane-style)]
    (calc-ink-contrast ink fill alpha gradient-colors)))

(defn calc-text-contrast--lit
  "The same under the light that leaves the text the least of it"
  [pane-style alpha gradient-colors]
  (let [{:pane/keys [fill ink--lit light--pointed light--edited light--chosen]} (get-style pane-style)]
    (reduce min 21
            (for [light [light--pointed light--edited light--chosen]
                  under gradient-colors]
              (->> (hsl->rgb under)
                   (lay-over (hsl->rgb fill) alpha)
                   (lay-over (hsl->rgb light) (:a light))
                   (calc-contrast--rgb (hsl->rgb ink--lit)))))))

(defn calc-lift
  "How much brighter a light makes the pane where it does least for it, in steps of 255.
   Below zero it darkens."
  [pane-style light alpha gradient-colors]
  (let [fill           (hsl->rgb (:pane/fill (get-style pane-style)))
        get-brightness #(/ (reduce + %) 3)]
    (->> gradient-colors
         (map (fn [under]
                (let [pane (lay-over fill alpha (hsl->rgb under))]
                  (* 255 (- (get-brightness (lay-over (hsl->rgb light) (:a light) pane))
                            (get-brightness pane))))))
         (reduce min 255))))

(defn- reads? [pane-style alpha gradient-colors]
  (and (<= min-contrast (calc-text-contrast pane-style alpha gradient-colors))
       (<= min-contrast--lit (calc-text-contrast--lit pane-style alpha gradient-colors))))

(defn calc-alpha
  "The lowest opacity at which the pane's text reads everywhere on the gradient, lit or not"
  [pane-style gradient-colors]
  (let [steps (inc (Math/round (/ (- max-alpha min-alpha) alpha-step)))]
    (or (->> (range steps)
             (map #(/ (Math/round (* 100.0 (+ min-alpha (* alpha-step %)))) 100.0))
             (some #(when (reads? pane-style % gradient-colors) %)))
        max-alpha)))

(assert (= 0.5 (calc-alpha :pane-style/light-on-dark [{:h 0 :s 0 :l 90}])))
(assert (= 0.75 (calc-alpha :pane-style/dark-on-light [{:h 0 :s 0 :l 100}])))
