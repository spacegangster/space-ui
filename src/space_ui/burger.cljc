(ns space-ui.burger
  "The button of a menu on a small screen.
   Two lines that turn into a cross. On a pane it has the ink of the pane, elsewhere it is light."
  (:require [space-ui.style.color-core :as cc]
            [space-ui.comp-attrs :as cfa]
            [space-ui.style.core-styles :as cs]
            [space-ui.style.spacings :as spacings]
            [space-ui.primitives :as prim]
            [space-ui.style.constants :as sc]
            [garden.stylesheet :as gs]))


(def style-rules
  (list
    [:.ui-v4-burger
     {:display         :flex
      :width           :40px
      :height          :40px
      :justify-content :space-around
      :align-items     :center
      :flex-direction  :column
      :position        :relative
      :cursor          :pointer
      :opacity         0.75
      :transition      "all 0.1s ease-in-out"}

     (gs/at-media {:min-width sc/dim-bp-mobile-px}
       [:&:hover
        {:height    :1.6em
         :opacity   1
         :transform "translateY(-0.15em)"}])

     [:&__row
      {:height           :2px
       :flex             "0 0 auto"
       :width            :24px
       :background       (prim/hsl-str cc/hsl-text-base-lod)
       :opacity          0.7
       :transition       "all 0.2s ease-in-out"
       :transform-origin :50%
       :will-change      :transform}]

     [:&--open
      {:display :block}
      [:>.ui-v4-burger__row
       {:transform  "rotateZ(45deg)"
        :left       :8px
        :position   :absolute
        :background (prim/hsl-str cc/hsl-text-base-lod)
        :opacity    0.9
        :top        :19px}
       [:&--closer
        {:transform "rotateZ(-45deg)"}]]]]
    ;; on a pane it has the ink of the pane
    [".ui-v4-pane .ui-v4-burger > .ui-v4-burger__row" {:background (cc/->ink 0.99)}]))


(defn face
  "v4 burger button.
   Props: :comp/colorscheme?, :comp/on-click, :comp/title, :comp/open?,
          :comp/pane-style (drives row color via g-colorscheme-background or explicit class)"
  [{:comp/keys [colorscheme? on-click title open? pane-style]}]
  (let [row-bg-class (cond
                       colorscheme? "g-colorscheme-background"
                       (contains? #{:pane-style/dark-on-light
                                    :pane-style/light-on-light}
                                  pane-style)
                       "ui-v4-burger__row--dol"
                       :else nil)]
    [:button.ui-v4-burger
     (cfa/data 'space-ui.burger/face {:type     :button
      :title    title
      :on-click on-click
      :class    (if open? "ui-v4-burger--open" "ui-v4-burger--closed")})
     [:div.ui-v4-burger__row
      {:class row-bg-class}]
     [:div.ui-v4-burger__row.ui-v4-burger__row--closer
      {:class row-bg-class}]]))
