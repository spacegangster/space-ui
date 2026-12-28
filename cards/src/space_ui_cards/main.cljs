(ns space-ui-cards.main
  "The page of the dev cards: a menu, a choice of ground, and the cards under it.
   ?card=checkbox shows one alone, ?ground=salt lays it on another ground."
  (:require [garden.core :as garden]
            [garden.stylesheet :as gs]
            [reagent.core :as rc]
            [reagent.dom :as rdom]
            [space-ui-cards.cards :as cards]
            [space-ui-cards.grounds :as grounds]
            [space-ui.bulb :as bulb]
            [space-ui.primitives :as prim]
            [space-ui.style.color-core :as cc]
            [space-ui.style.constants :as sc]
            [space-ui.style.core-styles :as cs]
            [space-ui.style.font-config :as fonts]
            [space-ui.style.motion :as motion]
            [space-ui.style.sheet :as sheet]
            [space-ui.style.spacings :as spacings]))


;;; Styles ;;;

(def ^:private ff-mono "ui-monospace, SFMono-Regular, Menlo, monospace")

(def ^:private style-rules
  (list
    [:body
     fonts/x:ff-system-ui
     {:background :none :-webkit-font-smoothing :antialiased}]
    [:.page
     fonts/type:body
     {:min-height :100vh
      :box-sizing :border-box
      :padding    (sc/d-step-x-px 8 3 16)
      :color      (cc/->ink 0.99)
      ;; what pops in starts larger than it is, a phone would widen the page for it
      :overflow-x :clip}
     [:p :ul :dl :dd :dt :h1 :h2 :h3 {:margin 0}]
     [:ul :dl {:padding 0 :list-style :none}]
     [:code {:font-family ff-mono :font-size :12px :line-height :20px}]
     [:a {:color :inherit}]]
    ;; the words that stand on no pane
    [:.page--deep {"--pane-ink" "40, 25%, 95%"}]
    [:.page--pale {"--pane-ink" "40, 5%, 20%"}]
    [:.ground {:position :fixed :inset 0 :z-index -1 :border-radius 0}]

    [:.columns
     {:display               :grid
      :grid-template-columns "144px minmax(0, 760px)"
      :justify-content       :center
      :gap                   (sc/d-step-x-px 8)}]
    [:.menu
     fonts/type:body-sm
     {:position :sticky :top spacings/gap:layout-px :align-self :start :display :grid :gap :4px
      :padding-top :8px}
     [:a {:text-decoration :none :opacity 0.7 :padding :4px :margin "0 -4px"
          :transition "opacity .1s ease-in-out" :border-radius :4px}
      ["&:hover" {:opacity 0.95}]
      ["&[aria-current]" {:opacity 0.99 :font-weight 600}]
      ["&:focus-visible" cs/mixin:glow--focus {:opacity 0.95}]]]
    [:.main {:display :grid :gap (sc/d-step-x-px 10)}]

    [:.intro {:display :grid :gap spacings/gap:section-px}
     [:h1 fonts/type:display]
     [:p {:max-width :56ch :font-size :20px :line-height 1.5}]
     ["p + p" fonts/type:body]
     [:a {:text-decoration :underline :text-underline-offset :3px}]
     [:&__code {:display :flex :flex-wrap :wrap :align-items :center :gap "8px 16px"}
      [:img {:display :block :height :20px}]]]
    [:.grounds {:display :flex :flex-wrap :wrap :gap spacings/gap:related-px}
     [:button
      fonts/type:label
      {:display :inline-flex :align-items :center :gap :8px :min-height spacings/h:control-px
       :padding "0 8px 0 0" :border :none :background :transparent :color :inherit
       :cursor :pointer :opacity 0.7 :border-radius :4px :transition "opacity .1s ease-in-out"}
      ["&:hover, &[aria-pressed=true]" {:opacity 0.99}]
      ["&:focus-visible" cs/mixin:glow--focus {:opacity 0.99}]
      ["&[aria-pressed=true]" {:font-weight 600}]
      [:i {:width :32px :height :32px :border-radius :8px
           :box-shadow (str "0 0 0 1px " (cc/->ink 0.35))}]]]

    [:.group {:display :grid :gap spacings/gap:section-px :scroll-margin-top :32px}
     [:h2 fonts/type:heading-lg]
     [:&__about {:max-width :60ch :opacity 0.9}]
     [:&__cards {:display :grid :gap (sc/d-step-x-px 0.5)}]]
    [:.card
     {:display               :grid
      :grid-template-columns "minmax(0, 5fr) minmax(0, 7fr)"
      :gap                   (sc/d-step-x-px 3 4)
      :padding               (sc/d-step-x-px 3)
      :scroll-margin-top     :32px}
     [:&__words {:display :grid :gap spacings/gap:tight-px :align-content :start}]
     [:h3 fonts/type:body {:font-weight 600}]
     [:&__about fonts/type:body-sm]
     [:pre {:margin "8px 0 0" :white-space :pre-wrap :overflow-wrap :anywhere :opacity 0.75
            :font-family ff-mono :font-size :12px :line-height :20px}]
     [:&__live {:min-width 0 :align-self :center}]]
    ;; one with no pane of its own keeps to the edge of the text
    [".card:not(.ui-v4-pane)" {:padding-left 0 :padding-right 0}]

    [".page > .card" {:max-width :760px :margin "0 auto"}]

    [:.stack {:display :grid :gap spacings/gap:related-px}]
    [:.row {:display :flex :flex-wrap :wrap :align-items :center :gap spacings/gap:related-px}]
    [:.field {:display :grid :gap :8px}
     [:span fonts/type:label]
     [:input :select {:width :100% :box-sizing :border-box}]]
    [:.with-switch {:display :flex :align-items :center :gap :16px}]

    [:.lit {:display :flex :flex-wrap :wrap :gap "0 16px" :padding "12px 16px"
            :transition "background-color .1s ease-in-out"}
     [:&__name {:flex "0 0 88px"}]
     [:&__when fonts/type:body-sm {:align-self :center :color (cc/->ink 0.8)}]]
    (gs/at-media {:hover :hover} [".lit--rest.lit:hover" cc/mixin:pane-lit])
    [".lit--pointed.lit" cc/mixin:pane-lit]
    [".lit--edited.lit" cc/mixin:pane-edited]
    [".lit--chosen.lit" cc/mixin:pane-chosen {:font-weight 500}]
    [".card__live > .stack:has(> .lit)" {:gap :4px}]

    [:.bulb-row {:display :flex :align-items :center :gap :12px :height :44px :padding "0 16px"
                 :transition "background-color .3s ease-out"}
     ["&:focus-within" cc/mixin:pane-edited]]
    [:.bare fonts/type:body {:flex 1 :min-width 0 :border :none :outline :none :background :none :color :inherit}]
    (bulb/build-rules {:bulb/pane ".bulb-pane" :bulb/centre "26px 22px"})

    [:.swatches {:display :grid :grid-template-columns "repeat(auto-fill, minmax(168px, 1fr))"
                 :gap spacings/gap:related-px}]
    [:.swatch fonts/type:body-sm {:display :grid}
     [:&__colour {:height :40px :border-radius :4px :margin-bottom :4px}]
     [:code {:opacity 0.75 :overflow-wrap :anywhere}]]
    [:.inks {:display :flex :flex-wrap :wrap :gap spacings/gap:section-px}]
    [:.ink {:display :grid :justify-items :start}
     [:&__letter {:font-size :32px :line-height 1.2 :font-weight 300}]
     [:code {:opacity 0.75}]]
    [:.steps {:display :grid :grid-template-columns "24px minmax(0, 1fr)" :gap "8px 16px"}
     [:dt {:text-align :end :font-variant-numeric :tabular-nums}]
     [:dd fonts/type:body-sm {:display :grid :grid-template-columns "64px minmax(0, 1fr)" :gap :16px :align-items :center}]
     [:&__bar {:height :8px :border-radius :2px :background (cc/->ink 0.6)}]]
    [:.corners {:display :flex :flex-wrap :wrap :gap spacings/gap:section-px}]
    [:.corner fonts/type:body-sm {:display :grid}
     [:&__shape {:width :64px :height :40px :margin-bottom :8px :background (cc/->ink 0.24)}]
     [:code {:opacity 0.75}]]
    [:.type-scale {:display :grid :gap :16px}]
    [:.t-display fonts/type:display]
    [:.t-heading-lg fonts/type:heading-lg]
    [:.t-heading-md fonts/type:heading-md]
    [:.t-heading-sm fonts/type:heading-sm]
    [:.t-body fonts/type:body]
    [:.t-body-sm fonts/type:body-sm]
    [:.t-caption fonts/type:caption]

    [:.checklist {:display :grid :gap :12px}
     [:li {:display :flex :align-items :center :gap :12px}]]
    [:.pop {:transform-origin "0 0"} motion/mixin:pop-in]
    [:.icons {:display :grid :grid-template-columns "repeat(auto-fill, minmax(88px, 1fr))" :gap "24px 8px"}
     [:li {:display :grid :justify-items :center :gap :8px :align-content :start}]
     [:code {:font-size :12px :line-height :16px :text-align :center :overflow-wrap :anywhere :opacity 0.75}]]

    (gs/at-media {:max-width :1000px}
      [:.columns {:grid-template-columns "minmax(0, 760px)" :gap (sc/d-step-x-px 4)}]
      [:.menu {:position :static :display :flex :flex-wrap :wrap :gap "4px 16px"}])
    (gs/at-media {:max-width :640px}
      [:.page {:padding (sc/d-step-x-px 4 1 10)}]
      [:.intro :.menu :.group>h2 :.group__about ".card:not(.ui-v4-pane)" {:padding-left :8px :padding-right :8px}]
      [:.intro [:h1 {:font-size :32px}]]
      [:.card {:grid-template-columns "minmax(0, 1fr)" :padding (sc/d-step-x-px 2)}]
      [:.t-display {:font-size :32px}])
    (gs/at-media {:prefers-reduced-motion :reduce} [:html {:scroll-behavior :auto}])))

(def ^:private css
  (str sheet/css (garden/css (prim/walk-compile-hsls style-rules))))


;;; The page ;;;

(defn- read-param [param]
  (.get (js/URLSearchParams. js/location.search) param))

(defonce ^:private atom:ground-id
  (rc/atom (or (keyword (read-param "ground")) :lake)))

(defonce ^:private atom:group-id (rc/atom (:group/id (first cards/groups))))

(defn- get-group-id-at
  "The last group that has begun above the line, the first one before that. `tops` is [[id top] …] down the page"
  [tops line]
  (or (first (last (take-while #(<= (second %) line) tops)))
      (ffirst tops)))
(assert (= ["a" "a" "b"] (map #(get-group-id-at [["a" 100] ["b" 500]] %) [0 100 500])))

(defn- track-group! []
  (when-let [tops (seq (for [{:group/keys [id]} cards/groups
                             :let [el (js/document.getElementById id)]
                             :when el]
                         [id (.-top (.getBoundingClientRect el))]))]
    (let [scroller js/document.documentElement
          at-end?  (and (pos? js/window.scrollY)
                        (<= (.-scrollHeight scroller) (+ 2 js/window.scrollY js/window.innerHeight)))]
      (reset! atom:group-id
              (if at-end?
                (first (last tops))
                (get-group-id-at tops (* 0.3 js/window.innerHeight)))))))

(defn- card-block [{:card/keys [id name about code bare? face]} pane-style]
  [:article.card {:id id :class (when-not bare? (cs/calc-pane-class pane-style))}
   [:div.card__words
    [:h3 name]
    [:p.card__about about]
    [:pre [:code code]]]
   [:div.card__live [face pane-style]]])

(defn- ground-menu [ground-id]
  [:div.grounds {:role "group" :aria-label "What the panes lie on"}
   (for [{:ground/keys [id name] :as ground} grounds/grounds]
     ^{:key id}
     [:button {:type         "button"
               :aria-pressed (= id ground-id)
               :on-click     #(reset! atom:ground-id id)}
      [:i {:style {:background (grounds/->css ground)}}]
      name])])

(defn- menu []
  ;; read before the loop: Reagent doesn't see what a lazy one reads
  (let [current-id @atom:group-id]
    [:nav.menu {:aria-label "Cards"}
     (for [{:group/keys [id name]} cards/groups]
       ^{:key id} [:a {:href (str "#" id) :aria-current (when (= id current-id) "location")} name])]))

(def ^:private url:github "https://github.com/spacegangster/space-ui")

(defn- badge [{:badge/keys [path label href]}]
  [:a {:href href}
   [:img {:src    (str "https://img.shields.io/github/" path)
          :alt    label
          :height 20}]])

(defn- code-line []
  [:div.intro__code
   [:a {:href url:github} "The code on GitHub"]
   [badge {:badge/path  "actions/workflow/status/spacegangster/space-ui/tests.yml?branch=master&label=tests"
           :badge/label "Whether the tests pass"
           :badge/href  (str url:github "/actions/workflows/tests.yml")}]
   [badge {:badge/path  "stars/spacegangster/space-ui?style=flat&label=stars&color=555"
           :badge/label "Stars on GitHub"
           :badge/href  (str url:github "/stargazers")}]])

(defn- whole [pane-style ground-id]
  [:div.columns
   [menu]
   [:main.main
    [:header.intro
     [:h1 "space-ui"]
     [:p "A design system and a set of components for ClojureScript, built around light. Panes of tinted glass lie "
      "on a gradient, and what you point at, edit or choose lights up."]
     [:p "Written with Reagent and Garden for " [:a {:href "https://lightpad.ai"} "Lightpad"]
      ", whose interface is made of it."]
     [code-line]
     [ground-menu ground-id]]
    (for [{:group/keys [id name about cards]} cards/groups]
      ^{:key id}
      [:section.group {:id id}
       [:h2 name]
       [:p.group__about about]
       [:div.group__cards
        (for [card cards]
          ^{:key (:card/id card)} [card-block card pane-style])]])]])

(defn- page []
  (let [ground     (grounds/get-ground @atom:ground-id)
        pane-style (grounds/->pane-style ground)
        card       (cards/get-card (read-param "card"))]
    [:div.page {:class (if (grounds/pale? ground) "page--pale" "page--deep")
                :style {"--pane-alpha" (grounds/calc-alpha ground)}}
     [:style css]
     [:div.ground {:style {:background (grounds/->css ground)}}]
     (if card
       [card-block card pane-style]
       [whole pane-style (:ground/id ground)])]))

(defn ^:dev/after-load render! []
  (rdom/render [page] (js/document.getElementById "root")))

(defn init []
  (render!)
  ;; the page is drawn by the script, so the browser hadn't found the place yet
  (some-> (seq (subs js/location.hash (min 1 (count js/location.hash))))
          (->> (apply str))
          js/document.getElementById
          .scrollIntoView)
  (js/window.addEventListener "scroll" track-group! #js {:passive true})
  (js/window.addEventListener "resize" track-group!)
  (track-group!))
