(ns space-ui.style.icons
  (:require [space-ui.primitives :as prim]
            [space-ui.style.mixins :as mixins]
            [space-ui.style.color-core :as cc]))


(def style-rules
  (prim/walk-compile-hsls
    (list
      [:.svg-note
       {:opacity 0.6}
       [:&__pencil
        {:stroke-width :1.2px}]
       [:&__border
        {:stroke-width :10.2px}]
       [:&__text-lines
        {:stroke-width :10.2px}]]

      [:.svg-icon
       (mixins/size :40px)
       {:display     :grid
        :align-items :center
        :max-width   :100%
        :max-height  :100%}
       mixins/control--hoverable
       [:&--bare-on-light
        :&--pane-on-dark
        {:color cc/hsl-text-base-dol}
        [:svg
         {:fill   :currentColor
          :stroke :currentColor}]]
       [:&--pane-on-light
        :&--bare-on-dark
        {:color cc/hsl-text-base-lod}
        [:svg
         {:fill   :currentColor
          :stroke :currentColor}]]
       [:&--outline>svg
        {:fill :none}]
       [:&--outline.svg-icon--bare-on-light>svg
        :&--outline.svg-icon--pane-on-dark>svg
        :&--outline.svg-icon--pane-on-light>svg
        :&--outline.svg-icon--bare-on-dark>svg
        {:fill :none}]]

      ;; drawn on a grid of 24, at its own size
      [:.svg-icon--lined
       (mixins/size :24px)]

      [:.svg-icon--external
       {:stroke-width 0}]

      [:.svg-icon--add
       (mixins/size :15px)
       {:stroke-width :16px}]

      [:.svg-icon--arrow-down-dashed
       (mixins/size :13px)
       {:stroke-width :16px}
       {:transform-origin "50% 50%"
        :transform        "rotate(90deg)"}]

      [:.svg-icon--arrow-right-dashed
       (mixins/size :13px)
       {:stroke-width :16px}]

      [:.svg-icon--arrow-left-dashed
       (mixins/size :13px)
       {:stroke-width :16px}
       {:transform-origin "50% 50%"
        :transform        "rotate(180deg)"}]

      [:.svg-icon--eraser
       (mixins/size :1.0rem)]

      [:.svg-icon--calendar
       (mixins/size :16px)
       {:stroke-width 0}
       [:svg {:fill :currentColor}]
       [:path {:fill :unset}]]

      [:.svg-icon--task-checkmark
       {:stroke-width :12px}]

      [:.svg-icon--star-filled
       {:stroke-width :8px
        :stroke       "hsl(40, 80%, 50%)"
        :fill         "hsl(40, 80%, 50%)"
        :filter       "drop-shadow(0px 0px 1px hsl(0, 0%, 40%))"}
       [:svg {:stroke "hsl(40, 80%, 50%)"
              :fill   "hsl(40, 80%, 50%)"}]
       [:polygon {:fill         :unset
                  :stroke       :unset
                  :stroke-width :unset
                  :filter       :none}]]

      [:.svg-icon--star-filled.svg-icon--pane-on-dark
       {:stroke "hsl(40, 80%, 74%)"
        :fill   "hsl(40, 80%, 64%)"
        :filter "drop-shadow(0px 0px 1px hsla(0, 0%, 90%, 0.3))"}
       [:svg {:stroke "hsl(40, 80%, 74%)"
              :fill   "hsl(40, 80%, 64%)"}]]

      [:.svg-icon--branches
       {:padding      :5px
        :stroke-width :12px}]
      [:.svg-icon--branches.svg-icon--active]

      [:.svg-icon--expand
       (mixins/size :17px)
       {:stroke-width :12px}]

      [:.svg-icon--expand-bigger
       (mixins/size :24px)
       {:stroke-width :10px}]

      [:.svg-icon--person
       (mixins/size :15px)
       {:stroke-width :16px}]

      [:.svg-icon--add.svg-icon--smaller
       (mixins/size :14px)]

      [:.svg-icon--settings
       (mixins/size :30px)
       {:stroke-width :8px}]

      [:.svg-icon--reset
       (mixins/size :14px)]

      [:.svg-icon--search
       (mixins/size :18px)]

      [:.svg-icon--music-2
       {:stroke-width 0}]

      [:.svg-icon--chevron-up
       :.svg-icon--chevron-down
       :.svg-icon--chevron-right
       :.svg-icon--chevron-left
       (mixins/size :14px)
       {:stroke-width :26px}]
      [:.svg-icon--chevron-left
       {:transform "rotateZ(180deg)"}]

      [:.svg-icon--edit
       (mixins/size :20px)]
      [:.svg-icon--close
       (mixins/size :16px)
       {:stroke-width :18px}]

      [:.svg-icon--hexagon
       {:stroke-width :14px}]

      [:.svg-icon--share
       (mixins/size :20px)
       {:display :inline-block}
       {:stroke-width :8px}
       {:transform "rotateZ(90deg)"}]

      [:.svg-icon--note
       (mixins/size :28px)]

      [:.svg-icon--active>.svg-note
       {:opacity 1}
       {:stroke :black}
       [:>.svg-note__pencil
        {:stroke-width :1.2px}]
       [:>.svg-note__border
        {:stroke-width :10.2px}]
       [:>.svg-note__text-lines
        {:stroke-width :10.2px}]]

      [:.svg-icon--task-v3-visibility
       (mixins/size :18px)]

      [:.svg-icon--visibility
       {:stroke-width :10px}]

      [:.svg-icon--fullscreen
       (mixins/size :15px)]

      [:.svg-icon--timeline
       (mixins/size :28px)
       {:fill :none}]

      #_[:.svg-icon--timeline.svg-icon--active
         {:opacity 1}]

      [:.svg-icon--sign-out
       (mixins/size :28px)
       {:transform "rotateZ(180deg)"}]
      ;; after the rules by name, whose sizes it keeps. Directions are drawn, not turned
      [:.svg-icon--fitted
       {:transform :none}
       [:>svg
        ["*" {:vector-effect :non-scaling-stroke}]]]
      [:.svg-icon--fitted.svg-icon--outline>svg
       {:fill :none}]
      [:.svg-icon--danger
       mixins/icon--danger]

      [:.svg-icon--managed-colors
       :.svg-icon--managed-colors:hover
       {:color  :initial
        :stroke :initial
        :fill   :initial}])))
