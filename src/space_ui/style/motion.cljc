(ns space-ui.style.motion
  "How things that open over the page move: the layers of the app,
   its popovers, the menus of the website's header. They arrive from in front of the page,
   fading in, and leave the way they came."
  (:require [garden.stylesheet :as gs]))

(def motion-ease "ease-in-out")
(def depth-px 14)
(def perspective-px 100)

(def pop-ms
  "A popover's entrance and exit: quicker than a layer,
   since it opens at the pointer, on a control the eye is already on."
  100)

(defn calc-depth
  "The transform of what stands `z` px in front of the page"
  [z]
  (str "perspective(" perspective-px "px) translateZ(" z "px)"))
(assert (= "perspective(100px) translateZ(14px)" (calc-depth depth-px)))

;; a layer's entrance: it fades in from in front of the page and settles onto it,
;; out of the anchor's corner (the transform-origin is its user's to set); no glass
(def keyframes:pop
  (list
    (gs/at-keyframes :evg2-pop-in
      [:from {:opacity 0 :transform (calc-depth depth-px)}]
      [:to {:opacity 1 :transform (calc-depth 0)}])
    (gs/at-keyframes :evg2-pop-fade [:from {:opacity 0}] [:to {:opacity 1}])))

(def mixin:pop-in
  "Needs keyframes:pop on the page. Reduced motion: no depth, it only fades."
  (list
    {:animation (str "evg2-pop-in " pop-ms "ms " motion-ease " both")}
    (gs/at-media {:prefers-reduced-motion :reduce}
      [:& {:animation-name :evg2-pop-fade}])))

(def ^:private pop-out (str pop-ms "ms " motion-ease))

(def mixin:pop-out
  "The exit of what stays in the page and is closed by a rule, not taken out by a script"
  (list
    {:opacity        0
     :transform      (calc-depth depth-px)
     :transition     (str "opacity " pop-out ", transform " pop-out)
     :pointer-events :none
     ;; for the keyboard; Safari and Firefox do not know it yet
     :interactivity  :inert}
    (gs/at-media {:prefers-reduced-motion :reduce}
      [:& {:transform :none}])))

(def mixin:details-pop-out
  "For the ::details-content of a <details>, only while it isn't [open]: what is in it is shown until
   its exit ends. On opening it would hide it for a frame, and a quick Tab would go past it.
   A browser that doesn't know it closes at once."
  {:transition (str "content-visibility " pop-ms "ms allow-discrete")})
