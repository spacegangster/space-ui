(ns space-ui.link
  "A link in a line of text, and one as a box, with an icon or without."
  (:require [space-ui.icons :as icons]
            [space-ui.bem :as vu]
            [space-ui.style.core-styles :as cs]
            [space-ui.style.color-core :as cc]
            [space-ui.style.spacings :as spacings]
            [space-ui.primitives :as prim]
            [space-ui.style.constants :as sc]))


(def style-rules
  [:.ui-v4-link
   cs/mixin:shared-br
   {:cursor          :pointer
    :text-decoration :inherit}

   [:&__label {:display :inline-block}]
   [:&__icon  {:display :inline-block}]

   [:&:active
    {:background (prim/hsla cc/hb 10 50 0.15)}]

   [:&--underline
    :&.g-underline
    {:text-decoration :underline}]

   [:&--fill
    {:padding-inline-start :16px
     :place-self      :stretch
     :justify-content :start}]

   [:&--box
    {:display        :inline-grid
     :grid-gap       spacings/gap:tight-px
     :grid-auto-flow :column
     :align-items    :center}]

   [:&--main
    :&--bordered
    cs/mixin:shared-br
    {:padding  ".6em .8em"
     :border   (prim/border-solid cc/hsl-btn-border)}]

   [:&--round
    {:border-radius :50%}]

   ["&--luminous&--active"
    {:text-shadow (prim/glow-text 0.7 {:a 0.5})}]])


(def top-right-arrow "⇗")


(defn inline
  [{:link/keys
    [title on-click class href label attrs
     target-blank? outer? colorscheme? mods
     main? active?] :as params}]
  (let [css-class
        (-> (vu/bem-str :ui-v4-link :underline mods {:main main? :active active?})
            (str (when active? " g-active")
                 (when colorscheme? " g-colorscheme-control-text")
                 (when class (str " " (name class)))))]
    [:a.g-inline
     (cond-> {:href href :title title
              :on-click on-click :class css-class}
             attrs (->> (merge attrs))
             outer? (assoc :rel "noopener")
             (or outer? target-blank?) (assoc :target "_blank"))
     label]))


(defn box
  [{:comp/keys [icon icon-alt icon-size icon-after
                title on-click css-class class href url label attrs
                plain? target-blank? outer? colorscheme? underline? fill?
                mods
                main? luminous? active? round? bordered?] :as params}]
  (let [href (or href url)
        css-class-fin
        (-> (vu/bem-str :ui-v4-link mods
                        {:box true
                         :main main? :round round? :active active?
                         :mods/fill fill?
                         :luminous luminous? :bordered bordered?})
            (str (when active? " g-active")
                 (when underline? " g-underline")
                 (when colorscheme? " g-colorscheme-control-text")
                 (when css-class (str " " (name css-class)))
                 (when class (str " " (name class)))))]
    [:a.g-nolink
     (cond-> {:href href :title (or title icon-alt)
              :on-click on-click :class css-class-fin}
             attrs (->> (merge attrs))
             outer? (assoc :rel "noopener")
             (or outer? target-blank?) (assoc :target "_blank"))
     (when icon
       [:div.ui-v4-link__icon
        {:class (when colorscheme? :g-colorscheme-control-icon)
         :title icon-alt}
        (if (vector? icon)
          icon
          (icons/icon icon
           #:icon{:size icon-size :active? active? :colorscheme? colorscheme?}))])
     (when label
       (if plain?
         label
         [:div.ui-v4-link__label label]))
     (when icon-after
       [:div.ui-v4-link__icon.ui-v4-link__icon--after
        {:class (when colorscheme? :g-colorscheme-control-icon)
         :title icon-alt}
        (if (vector? icon-after)
          icon-after
          (icons/icon icon-after
           #:icon{:size icon-size :active? active? :colorscheme? colorscheme?}))])]))
