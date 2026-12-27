(ns space-ui.inputs.checkbox
  "The box that says done: an outline while open, filled once done. A pen writes the tick in it.
   For a yes or no in a form there are checkbox-boolean and checkbox-switch."
  (:require [garden.stylesheet :as gs]
            [space-ui.comp-attrs :as cfa]
            [space-ui.style.color-core :as cc]
            [space-ui.style.core-styles :as cs]))


;;; Time ;;;

(def complete-ms
  "Completing is one gesture: the mark and whatever goes with it, such as a strike across
   the title, start together and end together, in this time. Long enough to see a hand write
   the tick, short enough for something done tens of times a day."
  360)

(def reopen-ms
  "Reopening takes both back, together too, and quicker."
  160)

(def strike-ease
  "An even stroke, near the tick's own pace. A strong ease-out has the line
   across in half the time, so it reads as done before the tick."
  "cubic-bezier(0.45, 0.05, 0.55, 0.95)")

(def animation:settle
  "The box settles once the tick is written, instead of jumping under it"
  (str "ui-v4-check-settle .28s ease-out " complete-ms "ms"))


;;; Marks ;;;

(def tick-path
  "A tick as a pen writes it: a short curved stroke down, a longer flick up."
  "M3.1 8.7 C4.4 9.5 5.7 11 6.5 12.9 C7.9 9.3 10.1 5.9 13.4 3.3")

(defn hand-tick
  "Hidden while open; on done the pen draws it: down, a beat, up. A transition, so what is
   done already does not write itself again on mount. Takes the colour of the text around it."
  [checked?]
  [:svg.ui-v4-tick {:class (when checked? "ui-v4-tick--on") :viewBox "0 0 16 16" :aria-hidden "true"}
   [:path {:d tick-path :pathLength 1}]])

(defn hand-fill
  "For what has nothing to tick off, it happened or it did not: the shape fills.
   --ui-v4-check-fill gives it another colour than the ink's."
  [checked?]
  [:span.ui-v4-fill {:class (when checked? "ui-v4-fill--on") :aria-hidden "true"}])


;;; Styles ;;;

(def mark-rules
  "The marks alone, for a control with a shape of its own. It needs position: relative."
  (list
    [:.ui-v4-tick
     {:position :absolute :inset 0 :margin :auto :width "76%" :height "76%" :overflow :visible
      :fill :none :stroke :currentColor :stroke-width 2
      :stroke-linecap :round :stroke-linejoin :round}
     [:path
      {:stroke-dasharray  "1 2"
       ;; a hair past the start, or the round cap leaves a dot
       :stroke-dashoffset 1.02
       :opacity           0
       :transition        (str "stroke-dashoffset " reopen-ms "ms ease, opacity 0s " reopen-ms "ms")}]]
    [".ui-v4-tick--on path"
     {:stroke-dashoffset 0
      :opacity           1
      ;; the short stroke is 0.31 of the length; the pen rests at the turn
      :transition        (str "stroke-dashoffset " complete-ms "ms linear(0, 0.31 30%, 0.34 42%, 0.8 78%, 1), opacity 0s")}]
    [:.ui-v4-fill
     {:position      :absolute
      ;; laps the border, so no seam shows between the two
      :inset         "-1px"
      :border-radius :inherit
      :background    (str "var(--ui-v4-check-fill, " (cc/->ink 0.99) ")")
      :transform     "scale(0)"
      :transition    (str "transform " reopen-ms "ms ease")}]
    [:.ui-v4-fill--on {:transform "none" :transition (str "transform " complete-ms "ms " strike-ease)}]
    (gs/at-keyframes :ui-v4-check-settle
      [:0% {:transform "scale(1)"}] [:40% {:transform "scale(1.16)"}] [:to {:transform "scale(1)"}])
    (gs/at-media {:prefers-reduced-motion :reduce}
      [".ui-v4-tick path, .ui-v4-tick--on path, .ui-v4-fill, .ui-v4-fill--on" {:transition :none}])))

(def style-rules
  (list
    mark-rules
    [:.ui-v4-check
     (merge
       {:display         :inline-flex
        :align-items     :center
        :justify-content :center
        :flex-shrink     0
        :position        :relative
        :width           :20px
        :height          :20px
        :padding         0
        ;; a line alone doesn't show the fade of a control, so it is strong and the box fades
        :border          (str "1px solid " (cc/->ink 0.7))
        :background      :transparent
        :color           (cc/->ink 0.99)
        :font-size       :14px
        :line-height     1
        :opacity         0.7
        :cursor          :pointer
        :touch-action    :manipulation
        :transition      "opacity .1s ease-in-out, border-color .1s ease-in-out"}
       cs/radius:check)
     ;; what takes the tap is 28px, from inside the 1px border
     ["&::before" {:content "''" :position :absolute :inset :-5px}]
     ["&:hover" {:opacity 0.95}]
     ["&:not(.ui-v4-check--on):hover" {:border-color (cc/->ink 0.95)}]
     ["&:focus-visible" cs/mixin:glow--focus {:opacity 0.95}]]
    [:.ui-v4-check--on
     {:background   (cc/->ink 0.99)
      :border-color (cc/->ink 0.99)
      :color        (cc/->paper 0.98)}
     ["&:hover" {:background (cc/->ink 0.9)}]]
    [".ui-v4-check--on:has(> .ui-v4-tick)" {:animation animation:settle}]
    ;; the box itself stays clear while the shape grows in it
    [".ui-v4-check--on:has(> .ui-v4-fill)"
     {:background :transparent}
     ["&:hover" {:background :transparent}]]
    (gs/at-media {:prefers-reduced-motion :reduce}
      [".ui-v4-check--on:has(> .ui-v4-tick)" {:animation :none}])))


;;; View ;;;

(defn face
  "The label says what a press does: Mark done, Reopen."
  [{:comp/keys [checked? label mark class on-click]}]
  [:button.ui-v4-check
   (cfa/data 'space-ui.inputs.checkbox/face
             {:class        (str (when checked? "ui-v4-check--on ") class)
              :type         "button"
              :title        label
              :aria-label   label
              :aria-pressed (str (boolean checked?))
              :on-click     on-click})
   (case (or mark :mark/tick)
     :mark/tick (hand-tick checked?)
     :mark/fill (hand-fill checked?))])
