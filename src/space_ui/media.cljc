(ns space-ui.media
  (:require [space-ui.image :as image]
            [space-ui.video :as video]
            [space-ui.primitives :as prim]
            [space-ui.bem :as bem]
            [garden.stylesheet :as gs]
            [space-ui.style.constants :as sc]))

(def dim-preview-height :80px)

(def style-rules
  (list
    [:picture
     {:line-height 0}]

    [:.media.g-active>picture
     :.media.g-active>video
     {:box-shadow "0 0 2px white"}]

    [:.media
     {:display     :grid
      :align-items :center
      :overflow    :hidden
      :border-radius :5px}
     [:&--preview
      {:position :relative
       :width "100%"}
      [:&:before
       {:content "\"\""
        :display "block"
        :padding-top "56.25%"}]
      [:>picture
       {:position "absolute"
        :top 0
        :left 0
        :width "100%"
        :height "100%"}
       [:>img
        {:width "100%"
         :height "100%"
         :object-fit "cover"}]]
      [:>video
       {:position "absolute"
        :top 0
        :left 0
        :width "100%"
        :height "100%"
        :object-fit "cover"}]]]

    [:.media-gallery
     {:width 0
      :min-width "100%"}
     (prim/grid
       {:grid/gap         :8px
        :grid/place-items :stretch
        :grid/template
        [["main" :1fr]
         ["previews" :auto]
         [:100%]]})
     [:&__main
      {:position    :relative
       :width      "100%"}
      [:&:before
       {:content "\"\""
        :display "block"
        :padding-top "56.25%"}]
      [:>.media
       {:position "absolute"
        :top 0
        :left 0
        :width "100%"
        :height "100%"}]]

     [:&__previews
      {:display           :grid
       :grid-gap          :8px
       :grid-auto-flow    :column
       :width             0
       :min-width         :100%
       :grid-auto-columns "minmax(120px, 1fr)"
       :overflow          :auto}
      [:&>.media
       {:cursor :pointer}]
      (gs/at-media sc/mq:phone-and-smaller
        {:grid-auto-columns "minmax(80px, 1fr)"
         :grid-gap :4px})]

     (gs/at-media sc/mq:phone-and-smaller
       {:grid-gap :4px
        :width "100%"
        :margin "0 auto"})]

    [:.media-gallery__main__progress
     {:position :absolute
      :bottom :0px
      :left :3px
      :width "calc(100% - 6px)"
      :height :3px
      :border-radius :5px
      :background "linear-gradient(90deg, hsla(210, 90%, 98%, 0.3), hsla(220, 90%, 95%, 0.3))"
      :z-index 1}
     [:&-bar
      {:height :100%
       :width 0
       :background "linear-gradient(90deg, hsla(210, 90%, 95%, 0.5), hsla(220, 90%, 80%, 0.7))"
       :transition "width linear"}]]))


(defn single-media
  [{media-name  :media/name
    media-type  :media/type
    :img/keys   [alt srcset sizes css-class]
    :media/keys [alt srcset sizes css-class css-class--container active?]
    :as         media}]
  (if (= :media.type/video media-type)
    [:div.media.media--video
     {:class (bem/join css-class--container css-class (if active? :g-active))}
     (video/face media)]
    [:div.media.media--picture
     {:class (bem/join css-class--container css-class (if active? :g-active))}
     (image/picture media)]))


(defn gallery [medias]
  [:div.media-gallery
   [:div.media-gallery__main
    (single-media (assoc (first medias) :media/css-class :media--main))]
   [:div.media-gallery__previews
    (when-let [medias (some-> medias not-empty vec
                              (assoc-in [0 :media/active?] true))]
      (doall
        (for [media medias]
          (single-media (assoc media :media/css-class :media--preview)))))]])

(defn face
  [{media-name  :media/name
    :img/keys   [alt srcset sizes css-class]
    :media/keys [alt sources sizes css-class]
    :as         media}]
  (if (or (vector? media) (seq? media))
    (gallery media)
    (single-media (assoc media :media/css-class :media--main))))
