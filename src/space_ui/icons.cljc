(ns space-ui.icons
  "The icons of the interface and what draws them:
  [icon :icons/close] -> <div class=svg-icon svg-icon--close><svg>…</svg></div>
  An icon of your own is passed as hiccup in place of the name.
  [icon :icons/close {:icon/line :line/fine}] -> the same in one hand with all the others, see icons-lined"
  (:require [clojure.string :as str]
            [clojure.walk :as walk]
            [space-ui.bem :as bem]
            [space-ui.icons-lined :as icons-lined]
            [space-ui.icons-older :as icons-older]))


;;;; Drawn with a line, on a grid of 24 ;;;;

(defn- s24 [& body]
  (into [:svg {:xmlns           "http://www.w3.org/2000/svg"
               :viewBox         "0 0 24 24"
               :fill            "none"
               :stroke          "currentColor"
               :stroke-width    1.7
               :stroke-linecap  "round"
               :stroke-linejoin "round"}]
        body))

(def person
  "Head + shoulders."
  (s24
    [:circle {:cx 12 :cy 8 :r 3.4}]
    [:path {:d "M5.4 19.2c1.3-3.5 3.8-5.1 6.6-5.1s5.3 1.6 6.6 5.1"}]))

(def gear
  "Settings — hex nut + hub (reads clean at 18px)."
  (s24
    [:path {:d "M12 3.5 18.5 7.2v9.6L12 20.5 5.5 16.8V7.2Z"}]
    [:circle {:cx 12 :cy 12 :r 3.1}]))

(def globe
  "Integrations / world."
  (s24
    [:circle {:cx 12 :cy 12 :r 8.2}]
    [:path {:d "M3.8 12h16.4"}]
    [:path {:d "M12 3.8c2.5 2.7 3.7 5.5 3.7 8.2s-1.2 5.5-3.7 8.2c-2.5-2.7-3.7-5.5-3.7-8.2s1.2-5.5 3.7-8.2Z"}]))

(def apps
  "App management — 2×2 tile grid."
  (s24
    [:rect {:x 4 :y 4 :width 6.4 :height 6.4 :rx 1.2}]
    [:rect {:x 13.6 :y 4 :width 6.4 :height 6.4 :rx 1.2}]
    [:rect {:x 4 :y 13.6 :width 6.4 :height 6.4 :rx 1.2}]
    [:rect {:x 13.6 :y 13.6 :width 6.4 :height 6.4 :rx 1.2}]))

(def card
  "Payment card."
  (s24
    [:rect {:x 3.4 :y 6.2 :width 17.2 :height 11.6 :rx 1.8}]
    [:path {:d "M3.4 10.2h17.2"}]
    [:path {:d "M7.2 14.8h4.2"}]))

(def database
  "Data cylinder."
  (s24
    [:ellipse {:cx 12 :cy 6.4 :rx 7.2 :ry 2.6}]
    [:path {:d "M4.8 6.4v11.2c0 1.4 3.2 2.6 7.2 2.6s7.2-1.2 7.2-2.6V6.4"}]
    [:path {:d "M4.8 12c0 1.4 3.2 2.6 7.2 2.6s7.2-1.2 7.2-2.6"}]))

(def badge
  "Medal / plan badge."
  (s24
    [:circle {:cx 12 :cy 9.2 :r 5.4}]
    [:path {:d "M9.2 13.8 8 20.2 12 17.8 16 20.2 14.8 13.8"}]))

(def archive-box
  "Archive / export box."
  (s24
    [:path {:d "M4.2 8.2h15.6v10.6a1.6 1.6 0 0 1-1.6 1.6H5.8a1.6 1.6 0 0 1-1.6-1.6Z"}]
    [:path {:d "M3.4 4.6h17.2v3.6H3.4Z"}]
    [:path {:d "M10 12.4h4"}]))

(def coin
  "Plan coin."
  (s24
    [:circle {:cx 12 :cy 12 :r 8.2}]
    [:circle {:cx 12 :cy 12 :r 5.2}]
    [:path {:d "M12 8.4v7.2"}]
    [:path {:d "M10.2 10.2c.6-.8 1.4-1.1 2.2-1.1 1.3 0 2.2.7 2.2 1.8s-.9 1.7-2.2 1.7c-1.2 0-2.1.6-2.2 1.7.1 1 .9 1.7 2.2 1.7.9 0 1.7-.4 2.2-1.1"}]))

(def receipt
  "Billing receipt."
  (s24
    [:path {:d "M7 3.8h10a1.4 1.4 0 0 1 1.4 1.4v14.2l-2.1-1.3-2.1 1.3-2.2-1.3-2.1 1.3-2.1-1.3-2.2 1.3V5.2A1.4 1.4 0 0 1 7 3.8Z"}]
    [:path {:d "M9.2 8.4h5.6M9.2 11.4h5.6M9.2 14.4h3.4"}]))

(def shield
  "Heater with a check mark."
  (s24
    [:path {:d "M12 3.2 19.2 6.4v6.2c0 4.2-2.9 7.1-7.2 8.4-4.3-1.3-7.2-4.2-7.2-8.4V6.4Z"}]
    [:path {:d "M8.6 12.2 11 14.6 15.6 9.4"}]))

(def external
  "Open-in-new: square + arrow out."
  (s24
    [:path {:d "M14 4.6h5.4V10"}]
    [:path {:d "M10.2 13.8 19.4 4.6"}]
    [:path {:d "M17.8 14.2v4.4a1.4 1.4 0 0 1-1.4 1.4H5.4A1.4 1.4 0 0 1 4 18.6V7.6A1.4 1.4 0 0 1 5.4 6.2h4.4"}]))

(def timeline
  "Timeflow — exact 5-rounded-square zoom stream from mobile tabs (`svgs/timeline`),
   framed tightly for 24–28px nav icons."
  [:svg {:xmlns           "http://www.w3.org/2000/svg"
         :viewBox         "20 20 522 522"
         :fill            "none"
         :stroke          "currentColor"
         :stroke-width    33
         :stroke-linecap  "round"
         :stroke-linejoin "round"}
   [:path {:d "M501.8,118.9H462c-10.1,0-18.3-8.2-18.3-18.3V60.8c0-10.1,8.2-18.3,18.3-18.3h39.8c10.1,0,18.3,8.2,18.3,18.3v39.8C520.1,110.7,511.9,118.9,501.8,118.9z"}]
   [:path {:d "M100.6,520.1H60.8c-10.1,0-18.3-8.2-18.3-18.3V462c0-10.1,8.2-18.3,18.3-18.3h39.8c10.1,0,18.3,8.2,18.3,18.3v39.8C118.9,511.9,110.7,520.1,100.6,520.1z"}]
   [:path {:d "M443.8,221.2h-84.1c-10.1,0-18.3-8.2-18.3-18.3v-84.1c0-10.1,8.2-18.3,18.3-18.3h84.1c10.1,0,18.3,8.2,18.3,18.3v84.1C462,213,453.9,221.2,443.8,221.2z"}]
   [:path {:d "M202.9,462h-84.1c-10.1,0-18.3-8.2-18.3-18.3v-84.1c0-10.1,8.2-18.3,18.3-18.3h84.1c10.1,0,18.3,8.2,18.3,18.3v84.1C221.2,453.9,213,462,202.9,462z"}]
   [:path {:d "M349.5,367.8H213.1c-10.1,0-18.3-8.2-18.3-18.3V213.1c0-10.1,8.2-18.3,18.3-18.3h136.4c10.1,0,18.3,8.2,18.3,18.3v136.4C367.8,359.6,359.6,367.8,349.5,367.8z"}]])

(def sign-out
  "Door frame + arrow leaving."
  (s24
    [:path {:d "M10.2 4.6H6.8A1.4 1.4 0 0 0 5.4 6v12a1.4 1.4 0 0 0 1.4 1.4h3.4"}]
    [:path {:d "M13.2 12h7.2"}]
    [:path {:d "M17.2 8.2 21 12l-3.8 3.8"}]))

(def filter-reset
  "A funnel with an x: the filter is taken off"
  (s24
    [:path {:d "M3 4.5h16l-6.2 7.3v3.4M3 4.5l6.2 7.3v7.7l2.4-1.3"}]
    [:path {:d "M15.5 15.5l5 5M20.5 15.5l-5 5"}]))

(def nav-collapse
  "Collapse left rail."
  (s24
    [:path {:d "M5.4 5.4v13.2"}]
    [:path {:d "M18.6 12H10.2"}]
    [:path {:d "M13.8 8.4 10.2 12l3.6 3.6"}]))

(def nav-expand
  "Expand left rail."
  (s24
    [:path {:d "M5.4 5.4v13.2"}]
    [:path {:d "M9.4 12h8.4"}]
    [:path {:d "M14.2 8.4 17.8 12l-3.6 3.6"}]))

(def tag-plus
  "New tag."
  (s24
    [:path {:d "M6.2 8.4 12 4l5.8 4.4v9.8a2 2 0 0 1-2 2H8.2a2 2 0 0 1-2-2Z"}]
    [:path {:d "M12 10.8v6M9 13.8h6"}]))

(def unfold
  "Open all: the two halves go apart."
  (s24
    [:path {:d "M7.6 8.8 12 4.4l4.4 4.4M7.6 15.2l4.4 4.4 4.4-4.4"}]))

(def fold
  "Close all: the two halves come together."
  (s24
    [:path {:d "M7.6 4.8 12 9.2l4.4-4.4M7.6 19.2l4.4-4.4 4.4 4.4"}]))

(def zoom-in
  (s24
    [:circle {:cx 10.8 :cy 10.8 :r 6.6}]
    [:path {:d "M15.6 15.6 20 20M10.8 8.2v5.2M8.2 10.8h5.2"}]))

(def zoom-out
  (s24
    [:circle {:cx 10.8 :cy 10.8 :r 6.6}]
    [:path {:d "M15.6 15.6 20 20M8.2 10.8h5.2"}]))

(def centre
  "Back to the middle: the corners of the frame and what is in it."
  (s24
    [:path {:d "M4.6 8.6v-2a2 2 0 0 1 2-2h2M15.4 4.6h2a2 2 0 0 1 2 2v2M19.4 15.4v2a2 2 0 0 1-2 2h-2M8.6 19.4h-2a2 2 0 0 1-2-2v-2"}]
    [:circle {:cx 12 :cy 12 :r 2.6}]))


;;;; By name ;;;;

(def icons--line
  "Strokes only: nothing may fill their insides"
  {:icons/external             external
   :icons/timeline             timeline
   :icons/sign-out             sign-out
   :icons/person               person
   :icons/gear                 gear
   :icons/globe                globe
   :icons/apps                 apps
   :icons/card                 card
   :icons/database             database
   :icons/archive-box          archive-box
   :icons/shield               shield
   :icons/receipt              receipt
   :icons/coin                 coin
   :icons/badge                badge
   :icons/filter-reset         filter-reset
   :icons/unfold               unfold
   :icons/fold                 fold
   :icons/zoom-in              zoom-in
   :icons/zoom-out             zoom-out
   :icons/centre               centre
   :icons/tag-plus             tag-plus
   :icons/nav-collapse         nav-collapse
   :icons/nav-expand           nav-expand})

(def icons
  "What a name gives without :icon/line"
  (merge icons-older/icons icons--line))

(def outline-icon-ids
  (into #{:icons/add-tag :icons/add-note :icons/lock}
        (keys icons--line)))


;;;; Drawing ;;;;

(def ^:private svg-shape-tags
  #{:svg :path :circle :line :polyline :polygon :ellipse :rect :g})

(defn normalize-icon-svg
  "Keep outline glyphs as fill:none. Does not change stroke-width."
  [outline? svg]
  (if-not outline?
    svg
    (walk/postwalk
      (fn [x]
        (if-not (and (vector? x)
                     (keyword? (first x))
                     (svg-shape-tags (first x)))
          x
          (let [tag (first x)
                has-attrs? (map? (second x))
                attrs (if has-attrs? (second x) {})
                attrs' (cond-> attrs
                         true (assoc :fill "none")
                         (= :svg tag) (assoc :stroke "currentColor"))]
            (if has-attrs?
              (assoc x 1 attrs')
              (into [tag attrs'] (rest x))))))
      svg)))

(defn vec-w-attrs
  [[n-name ?props & children :as v] params]
  (if (map? ?props)
    (into [n-name (merge ?props params)] children)
    (into [n-name params] (cons ?props children))))

(defn force-params [icon params]
  (walk/postwalk
    (fn [x]
      (cond-> x
        (and (vector? x) (#{:svg :path} (first x)))
        (vec-w-attrs params)))
    icon))

(defn dissoc-stroke-width [icon]
  (walk/postwalk
    (fn [x] (cond-> x (map? x) (dissoc :stroke-width)))
    icon))

(defn- ->size-style [size]
  (when size
    #?(:cljs {:width size :height size}
       :clj  (let [size (if (number? size) (str size "px") (name size))]
               (str "width: " size "; height: " size)))))

(defonce ^{:private true :doc "Options under those of every icon"} atom:look (atom nil))

(defn set-look!
  "How the icons of an app are drawn when they don't say so themselves, set once, at its start:
   {:icon/line :line/fine, :icon/fitted? true}. Without it a name gives its older drawing"
  [look]
  (reset! atom:look look))

(defn- with-look
  "A fitted one takes a line only if it has a drawing for it: the others stay as they are.
   nil says nothing: a button passes on the line it was not given"
  [opts icon-name]
  (let [opts (merge-with #(if (nil? %2) %1 %2) @atom:look opts)]
    (cond-> opts
      (and (:icon/fitted? opts) (not (icons-lined/icons icon-name))) (dissoc :icon/line :icon/fitted?)
      (nil? (:icon/line opts)) (dissoc :icon/fitted?))))

(defn- outline? [icon-name opts]
  (if (and (:icon/line opts) (icons-lined/icons icon-name))
    (not (icons-lined/filled-ids icon-name))
    (:icon/outline? opts (contains? outline-icon-ids icon-name))))

(defn- ->class-name
  "The styles by an icon's name are measured for its older drawing. A fitted one is as big, and takes them"
  [icon-name line fitted?]
  (if (and line (not fitted?) (icons-lined/icons icon-name)) :lined icon-name))

(defn- resolve-icon [icon-name]
  (if (vector? icon-name)
    icon-name
    (get icons icon-name)))

(def line->width
  "The two thicknesses of a line, on a grid of 24"
  {:line/fine 1.3
   :line/bold 1.7})

(defn- set-line
  "The width is said on the grid of 24; an icon on another grid gets as much of its own"
  [svg line]
  (let [[_ _ w] (str/split (:viewBox (second svg) "0 0 24 24") #"\s+")
        w       #?(:cljs (js/parseFloat w) :clj (Double/parseDouble w))]
    (assoc-in svg [1 :stroke-width] (* (line->width line) (/ w 24)))))

(assert (= 2.6 (get-in (set-line [:svg {:viewBox "0 0 48 48"}] :line/fine) [1 :stroke-width])))

(defn- ->lined
  "What :icon/line asks for: the name's drawing of the one hand if it has one, with that line"
  [svg icon-name line fitted?]
  (cond-> (set-line (get icons-lined/icons icon-name svg) line)
    fitted? (icons-lined/fit icon-name)))

(defn icon
  "The first is the name of an icon or the icon itself, as hiccup; then :icon/name gives the class,
   and :icon/outline? says that nothing may fill its insides.
   :icon/line, :line/fine or :line/bold, is how thick its line is.
   :icon/fitted? draws it as big as the older drawing, its line stays that many pixels at any size"
  ([icon-name-or-v] (icon icon-name-or-v {}))
  ([icon-name-or-v opts]
   (let [icon-name (if (keyword? icon-name-or-v)
                     icon-name-or-v
                     (:icon/name opts))
         {:icon/keys [size line fitted? colorscheme? svg-params title mods inline?]
          :keys      [active? danger? :icon/no-stroke-width?] :as opts} (with-look opts icon-name)
         icon      (cond-> (resolve-icon icon-name-or-v)
                     line (->lined icon-name line fitted?))
         active?   (or active? (:icon/active? opts))
         danger?   (or danger? (:icon/danger? opts))
         mods2     (-> (dissoc opts :icon/name :icon/line :icon/fitted? :icon/size :icon/svg-params :icon/mods :active? :danger? :icon/inline?
                               :icon/css-class :icon/title :icon/colorscheme? :icon/outline?))
         css-class (bem/join (bem/bem-str :svg-icon (->class-name icon-name line fitted?) mods mods2
                                          {:outline (outline? icon-name opts) :fitted fitted?})
                             (if colorscheme? "g-colorscheme-control-icon")
                             (if inline? "g-display-ib")
                             (if active? "g-active")
                             (if danger? "g-danger"))]
     [:div {:style (->size-style size)
            :title title
            :class css-class}
      (cond-> (normalize-icon-svg (outline? icon-name opts) icon)
        svg-params (force-params (assoc svg-params :title title))
        no-stroke-width? (dissoc-stroke-width))])))

(defn icon2
  "The same with everything in one map; :icon/svg is an icon of your own, under the :icon/name"
  [{icon-name :icon/name :as opts}]
  (let [{:icon/keys
         [size title line fitted?
          mods      ; vector or a map of bem modifiers
          colorscheme? active? danger? on-click]
         :keys     [:icon/no-stroke-width?
                    :icon/viewbox
                    :icon/svg-params]
         :as       opts} (with-look opts icon-name)
        css-class (bem/join
                    (bem/bem-str :svg-icon (->class-name icon-name line fitted?) {::active active?, ::danger danger?} mods
                                 {:outline (outline? icon-name opts) :fitted fitted?})
                    (if colorscheme? :g-colorscheme-control-icon)
                    (if danger? :g-danger)
                    (if active? :g-active))
        icon-base (cond-> (or (:icon/svg opts) (resolve-icon icon-name))
                    line (->lined icon-name line fitted?))]

    [:div {:style    (->size-style size)
           :on-click on-click
           :title    title
           :class    css-class}
     (cond-> (normalize-icon-svg (outline? icon-name opts) icon-base)
       svg-params (force-params svg-params)
       viewbox (assoc-in [1 :viewBox] viewbox)
       no-stroke-width? (dissoc-stroke-width))]))
