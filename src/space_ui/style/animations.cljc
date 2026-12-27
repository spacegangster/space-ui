(ns space-ui.style.animations
  "CSS animation property groups and transition blueprints."
  (:require [space-ui.primitives :as prim]))


(defn pulse
  "constant pulse"
  [keyframes-name]
  {:animation-duration        :2s
   :animation-timing-function :ease-in-out
   :animation-name            keyframes-name
   :animation-iteration-count :infinite
   :animation-direction       :alternate
   :animation-fill-mode       :forwards})

(defn one-fill
  "this animation stays after play"
  [keyframes-name & [duration-ms]]
  (let [duration (cond (not duration-ms) :1000ms
                       (number? duration-ms) (str duration-ms "ms")
                       :else duration-ms)]
    {:animation-duration        duration
     :animation-timing-function :ease-in-out
     :animation-name            keyframes-name
     :animation-iteration-count 1
     :animation-fill-mode       :forwards}))

(defn pulse--one-out
  "this animation fades in and out"
  [keyframes-name]
  {:animation-duration         :1400ms
   :animation-timing-function  :ease-in-out
   :animation-name             keyframes-name
   :animation-iteration-count  2
   :animation-direction        :alternate})


(defn animation-oscillation-opacity []
  {:animation "1s ease-in-out :keyframes/oscillating-opacity infinite alternate"})


;;; Slide-down panel (collapse/expand) — blueprint for vertical reveal
;;;
;;; Usage: (let [s (slide-down-panel "40px")]  ; or (slide-down-panel 40 {:duration-ms 250})
;;;   [:.parent
;;;    [:&__panel (merge layout-styles (:collapsed s))]
;;;    [".parent--expanded .parent__panel" (:expanded s)]])
;;; Toggle by adding/removing the --expanded modifier on the parent.

(def default-slide-down-duration-ms 300)
(def default-slide-down-easing :ease-in-out)

(def fold-duration-ms
  "A branch or a group under its row, `space-ui.fold`. Shorter than a card, 300ms: one opens
   several in a row on the way to something."
  180)

(defn slide-down-panel
  "Returns {:collapsed map, :expanded map} for a vertical slide-down reveal.
   Use :collapsed on the panel element (includes transition). Toggle :expanded
   via a parent modifier class, e.g. [\".parent--expanded .panel\" (:expanded s)].

   height: panel height as number (px) or string (e.g. \"40px\").
   opts: optional {:duration-ms 300, :easing :ease-in-out}."
  [height & [opts]]
  (let [opts       (or opts {})
        duration   (get opts :duration-ms default-slide-down-duration-ms)
        easing     (get opts :easing default-slide-down-easing)
        height-str (prim/autopx height)
        transition (prim/transitions
                    ["transform" duration easing]
                    ["margin-bottom" duration easing]
                    ["opacity" duration easing])]
    {:collapsed (merge
                 {:transform     (str "translateY(-" height-str ")")
                  :margin-bottom (str "-" height-str)
                  :opacity       0}
                 {:transition transition})
     :expanded  {:transform     "translateY(0)"
                 :margin-bottom 0
                 :opacity      1}}))


;;; Slide-from-behind — JS-measured height + absolute bottom-anchored inner
;;;
;;; The top element sits above (z-index). Below it is a body wrapper with
;;; overflow:hidden and height:0 (collapsed). Inside is an absolutely positioned
;;; inner element anchored at bottom:0. A JS ref measures the inner's offsetHeight
;;; and sets the body's height to that value when expanded, creating a smooth
;;; slide-from-behind reveal. The inner content appears to emerge from behind the
;;; top element because it's bottom-anchored.
;;;
;;; Usage (Garden):
;;;   (let [sfb (slide-from-behind)]
;;;     [:.parent
;;;       [:&__top  (:top sfb)]
;;;       [:&__body (:body sfb)
;;;         [:&-inner (:body-inner sfb)]]])
;;;   ;; In the component, set :style {:height (if expanded? (str h "px") "0px")}
;;;   ;; on the body element, where h comes from a :ref on body-inner.

(defn slide-from-behind
  "Returns style maps for a slide-from-behind expand/collapse pattern.
   Keys: :top, :body, :body-inner.
   Body height is driven by JS measurement — set inline style {:height Npx|0px}.
   opts: {:duration-ms 300, :easing :ease-in-out, :top-z 10, :body-z 1}"
  [& [{:keys [duration-ms easing top-z body-z]
       :or   {duration-ms default-slide-down-duration-ms
              easing      default-slide-down-easing
              top-z       10
              body-z      1}}]]
  {:top        {:position :relative
                :z-index  top-z}
   :body       {:overflow   :hidden
                :height     0
                :position   :relative
                :z-index    body-z
                :transition (prim/transition "height" duration-ms easing)}
   :body-inner {:position :absolute
                :bottom   0
                :left     0
                :right    0}})

