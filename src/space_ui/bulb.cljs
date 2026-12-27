(ns space-ui.bulb
  "A surprise: one time in ten, when something on a dark pane begins to be edited, its checkbox
   is a small incandescent bulb and lights the pane. The other nine it has the usual even light.
   Decided once, as the focus comes in, so it stays as it is during the edit."
  (:require [space-ui.style.color-core :as cc]
            [space-ui.primitives :as prim]))


(def odds 0.1)

(defn bulb?
  "roll is from 0 to 1, 1 not included, as Math.random gives it"
  [roll]
  (< roll odds))

(assert (= 10 (count (filter bulb? (map #(/ % 100) (range 100))))))


(defn- on-focus [atom:bulb? ^js evt]
  ;; from one field of the pane to another is the same edit
  (when-not (.contains (.-currentTarget evt) (.-relatedTarget evt))
    (reset! atom:bulb? (bulb? (js/Math.random)))))

(defn get-attrs
  "For the pane's root. An attribute and not a class: a class React writes anew drops those
   the app sets by hand, g-focus among them."
  [atom:bulb?]
  {:on-focus  #(on-focus atom:bulb? %)
   :data-bulb (when @atom:bulb? "on")})


(defn- ->light [alpha]
  (prim/hsl-str (assoc cc/hsl-bulb :a alpha)))

(def ^:private lit
  ":is(:focus-within, :has([aria-haspopup][aria-expanded=true]))")

(defn build-rules
  "pane is the selector of a dark pane, centre the middle of its checkbox, as \"26px 22px\""
  [{:bulb/keys [pane centre]}]
  (let [bulb (str pane "[data-bulb]" lit)]
    (list
      [pane {:position :relative}]
      [(str pane "::after")
       {:content        "''"
        :position       :absolute
        :inset          0
        :border-radius  :inherit
        :pointer-events :none
        :opacity        0
        :transition     "opacity .3s ease-out"
        :background     (str "radial-gradient(circle at " centre ", "
                             (->light 0.3) ", " (->light 0.12) " 26px, "
                             (->light 0.06) " 110px, " (->light 0.03) " 260px)")}]
      [(str bulb bulb) {:background "var(--pane-fill)"}]
      [(str bulb "::after") {:opacity 1}]
      [(str bulb " .ui-v4-check")
       {:opacity      1
        :border-color "hsl(35, 100%, 90%)"
        :box-shadow   "0 0 6px hsla(33, 95%, 76%, 0.6)"}])))
