(ns space-ui.primitives
  (:require [clojure.string :as str]
            [clojure.walk :as walk]))

(def dim-step 8.0)


;; prop helpers

(defn vw [x] (str (float x) "vw"))
(defn vh [x] (str (float x) "vh"))
(defn px [x] (str (float x) "px"))
(defn em [x] (str (float x) "em"))
(defn pc [x] (str (float x) "%"))
(defn ms [x] (str (float x) "ms"))

(defn autopx [v]
  (cond-> v
          (number? v) (str "px")
          (keyword v) (name)))


(defn minmax [min max]
  (str "minmax(" (name min) ", " (name max) ")"))



;; Color : RGB helpers

(defn rgb [h s l]
  (str "rgb(" h ", " s ", " l ")"))
(assert (= "rgb(20, 20, 20)" (rgb 20 20 20)))

(defn rgba [h s l a]
  (str "rgba(" h ", " s ", " l ", " a ")"))
(assert (= "rgba(20, 20, 20, 0.3)" (rgba 20 20 20 0.3)))



;; Color : HSL manipulations

(defn- map->hsl-str
  [{:keys [h s l a] :as m
    :or   {h 0 s 0 l 0}}]
  (if a
    (str "hsla(" h ", " s "%, " l "%, " a ")")
    (str "hsl(" h ", " s "%, " l "%)")))

(defn hsla [h s l a]
  (str "hsla(" h ", " s "%, " l "%, " a ")"))

(defn hsl
  ([m]
   (assert (map? m))
   (if (:a m)
     (hsl (:h m) (:s m) (:l m) (:a m))
     (hsl (:h m) (:s m) (:l m))))
  ([h s l] (str "hsl(" h ", " s "%, " l "%)"))
  ([h s l a]
   (let [a (some-> a (min 1) (float) (.toFixed 2))]
     (str "hsla(" h ", " s "%, " l "%, " a ")"))))

(defn hsl-str
  ([map:hsl] (cond-> map:hsl (map? map:hsl) (map->hsl-str)))
  ([h s l] (str "hsl(" h ", " s "%, " l "%)"))
  ([h s l a] (str "hsla(" h ", " s "%, " l "%, " a ")")))
(assert (= "hsl(0, 0%, 100%)" (hsl-str {:l 100})))

(defn hsl-map? [v]
  (and (map? v) (or (:h v) (:s v) (:l v) (:a v))))

(defn auto-hsl [v]
  (cond-> v (hsl-map? v) hsl-str))
(assert (= "hsla(0, 0%, 0%, 0.5)" (auto-hsl {:a 0.5})))

(defn walk-compile-hsls [rules]
  (walk/postwalk auto-hsl rules))

(defn border-solid
  ([color] (border-solid 1 color))
  ([thickness color]
   (str (autopx thickness) " solid " (hsl-str color))))


(defn box-shadow-expr
  ([glow-radius-px glow-color-hsl]
   (str "0 0 " (px glow-radius-px) " " (auto-hsl glow-color-hsl)))
  ([x y glow-radius-px glow-color-hsl]
   (str (px x) " " (px y) " " (px glow-radius-px) " " (auto-hsl glow-color-hsl)))
  ([x y spread-px glow-radius-px glow-color-hsl]
   (str (px x) " " (px y) " " (px spread-px) " " (px glow-radius-px) " " (auto-hsl glow-color-hsl))))

(defn box-shadow-inset-expr
  ([glow-radius-px glow-color-hsl]
   (str "inset " (box-shadow-expr glow-radius-px glow-color-hsl)))
  ([x y glow-radius-px glow-color-hsl]
   (str "inset " (box-shadow-expr x y glow-radius-px glow-color-hsl)))
  ([x y spread-px glow-radius-px glow-color-hsl]
   (str "inset " (box-shadow-expr x y spread-px glow-radius-px glow-color-hsl))))


(defn mixin:glow-filter [glow-radius-px glow-color-hsl]
  {:filter (str "drop-shadow(" (box-shadow-expr glow-radius-px glow-color-hsl) ")")})
#?(:cljs (assert (= {:filter "drop-shadow(0 0 1px white)"} (mixin:glow-filter 1 "white"))))

(defn glow [glow-radius-px glow-color-hsl]
  (box-shadow-expr glow-radius-px glow-color-hsl))
(= "0 0 3px hsla(0, 0%, 100%, 0.8)" (glow 3 {:l 100, :a 0.8}))

(defn glow-inset [glow-radius-px glow-color-hsl]
  (str "inset 0 0 " (px glow-radius-px) " " (auto-hsl glow-color-hsl)))

(defn mixin:glow [glow-radius-px glow-color-hsl]
  {:box-shadow (box-shadow-expr glow-radius-px glow-color-hsl)})

(defn glow-text [r-px color]
  (str "0 0 " (autopx r-px) " " (auto-hsl color)))

(defn rotate-z [deg]
  (str "rotateZ(" deg "deg)"))
(defn rotate-x [deg]
  (str "rotateX(" deg "deg)"))
(defn rotate-y [deg]
  (str "rotateY(" deg "deg)"))

(defn translate-z [px]
  (str "translateZ(" (autopx px) ")"))

(defn translate-x [px]
  (str "translateX(" (autopx px) ")"))

(defn translate-y [px]
  (str "translateY(" (autopx px) ")"))

(defn translate-xy [x y]
  (str "translate(" (autopx x) ", " (autopx y) ")"))


(defn square [d]
  {:width  d
   :height d})

(defn scale [x]
  (str "scale(" x ")"))

(defn transforms [& exprs]
  {:transform (str/join " " exprs)})

(defn autoname [v]
  (cond-> v (keyword? v) name))
(assert (= "3px" (autoname :3px)))

(defn transition
  "Creates a single transition string: 'property duration easing'
   Example: (transition 'max-height' 200 'ease-in-out') => 'max-height 200ms ease-in-out'"
  [property duration easing]
  (str property " " (ms duration) " " (autoname easing)))

(defn transitions
  "Concatenates multiple transition strings with commas.
   Accepts either:
   - Multiple transition strings: (transitions 'max-height 200ms ease-in-out' 'padding 200ms ease-in-out')
   - Property/duration/easing tuples: (transitions ['max-height' 200 'ease-in-out'] ['padding' 200 'ease-in-out'])
   Example: (transitions 'max-height 200ms ease-in-out' 'padding 200ms ease-in-out')
            => 'max-height 200ms ease-in-out, padding 200ms ease-in-out'"
  [& args]
  (str/join ", "
            (map (fn [arg]
                   (if (vector? arg)
                     (apply transition arg)
                     arg))
                 args)))


(def direction-kw->str
  {:gradient/to-right  "to right"
   :gradient/to-left   "to left"
   :gradient/to-bottom "to bottom"
   :gradient/to-top    "to top"})

(defn radial-gradient
  ([color-stops]
   (str "radial-gradient(" (str/join ", " color-stops) ")"))
  ([center color-stops]
   (str "radial-gradient(" center ", " (str/join ", " color-stops) ")")))

(defn linear-gradient [direction & color-stops]
  (let [direction   (get direction-kw->str direction (name direction))
        color-stops (map auto-hsl color-stops)]
    (str "linear-gradient(" direction ", " (str/join ", " color-stops) ")")))

(comment
  (linear-gradient
    :gradient/to-right))

:animation/name
:animation/duration
:animation/easing
:animation/delay
:animation/iteration-count

:animation/fill-mode
:animation.fill-mode/none
:animation.fill-mode/forwards
:animation.fill-mode/backwards
:animation.fill-mode/both

:animation/direction
:animation.direction/alternate-reverse
:animation.direction/alternate
:animation.direction/reverse
:animation.direction/normal

(defn animation
  "note duration must be an integer for milliseconds"
  [{:animation/keys
    [duration easing delay iteration-count
     direction fill-mode] :as opts}]
  (let [name' (some-> (:animation/name opts) name)
        expr  [name'
               (some-> duration (str "ms"))
               (some-> easing autoname)
               (some-> delay (str "ms"))
               (some-> iteration-count autoname)
               (some-> direction autoname)
               (some-> fill-mode autoname)]]
    (str/join " " (filter some? expr))))

(defn animations [& animation-prms]
  {:animation (str/join ", " (map animation animation-prms))})

(defn poly-coord [[x y]]
  (str (autoname x) " " (autoname y)))

(defn polygon [& coords]
  (str "polygon("
       (clojure.string/join ", " (map poly-coord (partition 2 coords)))
       ")"))

(defn poly-clip [& points]
  (let [poly (apply polygon points)]
    {:clip-path         poly
     :-webkit-clip-path poly}))


(def parse-float
  #?(:clj #(cond-> % (string? %) (Double/parseDouble)) :cljs js/parseFloat))


(defn autostep [s]
  (let [s1      (autoname s)
        s2      (and (string? s1) (not-empty s1))
        matches (and s2 (re-matches #"^(\d+\.?\d*)(step)$" s2))]
    (if-not matches
      s
      (let [x      (parse-float (second matches))
            pixels (int (* (parse-float dim-step) x))]
        (str pixels "px")))))
(assert (= "24px" (autostep :3step)))
(assert (= "24px" (autostep "3step")))
(assert (= "26px" (autostep "3.25step")))

(def auto-expand
  (comp autopx autostep autoname))

(defn join-dims [& dims]
  (str/join " " (mapv auto-expand dims)))

(defn join-dim-vec [dims]
  (str/join " " (mapv auto-expand dims)))

(defn grid-template
  "Produces grid-template string
   ex:
   (grid-template
     [\"a b c\" :3px]
     [2 3 :4px])
   \"'a b c' 3px
     16px 24px 4px\""
  [& args]
  (let [[rows cols] ((juxt butlast last) args)
        -row-fn (fn [[areas-str row-dim]]
                  (str "'" areas-str "' " (auto-expand row-dim)))]
    (str
      (str/join "\n" (mapv -row-fn rows))
      "\n"
      "\n / "
      (join-dim-vec cols))))


(assert (= "'a b c' \n\n / 3px 4px 4px"
           (grid-template
             ["a b c"]
             [:3px 4 4])))

(assert (= "'a b c' 3px\n'a b c' 2px\n\n / 3px 4px 4px"
           (grid-template
             ["a b c" :3px]
             ["a b c" 2]
             [:3px 4 4])))

(defn grid [{:grid/keys [gap place-items template]}]
  {:display       :grid
   :grid-gap      gap
   :place-items   place-items
   :grid-template (apply grid-template template)})



(def operator->str
  {+ "+"
   - "-"
   * "*"
   / "/"})

(defn calc [& args]
  (str "calc("
       (str/join " "
                 (map (fn [arg]
                        (cond
                          (string? arg) arg
                          (operator->str arg) (operator->str arg)
                          :else (auto-expand arg)))
                      args))
       ")"))

(assert (= "calc(100% - 24px)" (calc "100%" - 24)))
(assert (= "calc(2px + 3em)" (calc :2px + :3em)))
(assert (= "calc(24px + 16px)" (calc :3step + :2step)))
(assert (= "calc(2px * 3px)" (calc :2px * 3)))
(assert (= "calc(100% / 2px)" (calc "100%" / 2)))

