(ns space-ui.inputs.select-multiple
  "Input allowing to select multiple options.
   Submits a set of selected values."
  (:require [garden.core :as garden]
            [space-ui.bem :as bem]
            [space-ui.style.constants :as sc]
            [space-ui.style.main-mixins :as mm]
            [space-ui.util.functions :as ui.f])
  #?(:cljs
     (:require [reagent.core :as rc]))
  #?(:clj (:import (java.util Set))))


(def class:base "select-multi-mk1")
(def class:item__input "select-multi-mk1__item__input")
(def class:item__label "select-multi-mk1__item__label")

(def sel:base (str "." class:base))
(def sel:item__input (str "." class:item__input))
(def sel:item__label (str "." class:item__label))

(def ^:private bg-enabled
  "linear-gradient(150deg, lch(79 92.72 136.86 / 0.55), lch(71 69.72 136.86 / 0.75))")

(def style-rules
  "Pill multi-select layout, radius, width/gap mods, and checked wash.
   Label chrome (border/bg/type) comes from classes on the label (e.g. ui-v4-input)."
  (list
    ;; Default: natural pill row. Width/gap mods below override.
    [:.select-multi-mk1
     {:border            :none
      :display           :grid
      :grid-auto-flow    :column
      :grid-auto-columns :max-content
      :width             :max-content
      :gap               "var(--comp-gap, 2px)"}
     [:&__item
      {:display   :grid
       :position  :relative
       :min-width 0}
      ;; hidden from the eye, not from the keyboard
      [:&__input
       {:position       :absolute
        :inset          0
        :margin         0
        :opacity        0
        :pointer-events :none}]]
     [".select-multi-mk1__item__label:hover"
      mm/mixin:glow--hover
      {:z-index 1}]
     [".select-multi-mk1__item__input:focus-visible + .select-multi-mk1__item__label"
      mm/mixin:glow--focus
      {:z-index 2}]
     ;; Descendant (not BEM &) so specificity beats `.ui-v4-input` when form CSS
     ;; is emitted before style-rules-ui-v4.
     [".select-multi-mk1__item__label"
      {:display         :flex
       :align-items     :center
       :justify-content :center
       :width           :100%
       :min-width       0
       :box-sizing      :border-box
       :white-space     :nowrap
       :overflow        :hidden
       :text-overflow   :ellipsis
       :line-height     1
       :padding         (sc/d-step-x-px 0.25)
       :user-select     :none
       :position        :relative}]]

    ;; Segment radii — outward 6px / inward 2px.
    [".select-multi-mk1 > :first-child .select-multi-mk1__item__label"
     {:border-radius (sc/d-step-x-px 0.75 0.25 0.25 0.75)}]
    [".select-multi-mk1 > :last-child .select-multi-mk1__item__label"
     {:border-radius (sc/d-step-x-px 0.25 0.75 0.75 0.25)}]
    [".select-multi-mk1 > :not(:first-child):not(:last-child) .select-multi-mk1__item__label"
     {:border-radius (sc/d-step-x-px 0.25)}]
    [".select-multi-mk1 > :only-child .select-multi-mk1__item__label"
     {:border-radius (sc/d-step-x-px 0.75)}]

    ;; :comp/width :width/full
    [".line__control--width-full .select-multi-mk1"
     ".select-multi-mk1--width-full"
     {:display           :grid
      :grid-auto-flow    :column
      :grid-auto-columns "minmax(0, 1fr)"
      :gap               "var(--comp-gap, 2px)"
      :width             :100%
      :max-width         :100%
      :min-width         0
      :box-sizing        :border-box
      :justify-self      :stretch}]
    [".line__control--width-full .select-multi-mk1 .select-multi-mk1__item"
     ".select-multi-mk1--width-full .select-multi-mk1__item"
     {:width     :100%
      :min-width 0}]

    ;; :comp/width :width/equal
    [:.select-multi-mk1--equal
     {:grid-auto-columns "1fr"}
     [".select-multi-mk1__item__label"
      {:padding-inline (sc/d-step-x-px 0.5)}]]

    ;; :comp/gap :gap/nogap
    [:.select-multi-mk1--nogap
     [".select-multi-mk1__item__label"
      {:border-radius :0}]
     ["> :first-child .select-multi-mk1__item__label"
      {:border-radius (sc/d-step-x-px 0.75 0 0 0.75)}]
     ["> :last-child .select-multi-mk1__item__label"
      {:border-radius (sc/d-step-x-px 0 0.75 0.75 0)}]
     ["> :only-child .select-multi-mk1__item__label"
      {:border-radius (sc/d-step-x-px 0.75)}]
     [".select-multi-mk1__item:not(:first-child) .select-multi-mk1__item__label"
      {:border-left-width         0
       :border-top-left-radius    0
       :border-bottom-left-radius 0
       :margin-left               "-1px"}]]

    ;; :comp/density :density/compact — wrap chip row for service / essay panels.
    ;; Uniform radius per cell (segment radii look wrong once items wrap).
    [:.select-multi-mk1--compact
     {:display         :flex
      :flex-wrap       :wrap
      :align-content   :flex-start
      :width           :100%
      :max-width       :100%
      :gap             (sc/d-step-x-px 0.5)}
     [".select-multi-mk1__item__label"
      {:padding       (sc/d-step-x-px 0.5 1)
       :height        :auto
       :font-size     :11px
       :line-height   1.2
       :border-radius (sc/d-step-x-px 0.5)}]
     ["> :first-child .select-multi-mk1__item__label"
      "> :last-child .select-multi-mk1__item__label"
      "> :not(:first-child):not(:last-child) .select-multi-mk1__item__label"
      "> :only-child .select-multi-mk1__item__label"
      {:border-radius (sc/d-step-x-px 0.5)}]]

    ;; Checked last so it beats label :hover/:focus from input mixins. Pills on a
    ;; UIv4 pane have their own glass: core-styles/style-rules-pills.
    [".select-multi-mk1__item__input:checked + .select-multi-mk1__item__label:not(.ui-v4-input)"
     ".select-multi-mk1__item__input:checked + .select-multi-mk1__item__label:not(.ui-v4-input):hover"
     ".select-multi-mk1__item__input:checked + .select-multi-mk1__item__label:not(.ui-v4-input):focus"
     ".select-multi-mk1__item__input:checked + .select-multi-mk1__item__label:not(.ui-v4-input):active"
     {:background bg-enabled
      :color      :inherit}]))

(def style-rules-buttons
  "Alias kept for callers that still require style-rules-buttons."
  style-rules)

(def style-buttons
  [:style
   (garden/css style-rules)])

(defn gap->root-mods
  "`:gap/nogap` → BEM `--nogap`; integer gap uses CSS var only."
  [gap]
  (when (= gap :gap/nogap) [:nogap]))


(defn density->root-mods
  "`:density/compact` → wrap chip row for dense service / essay panels."
  [density]
  (when (= density :density/compact) [:compact]))


(defn width->root-mods
  "`:width/full` — grid fills parent control column (equal fr columns).
   `:width/equal` — hug the widest label; columns share that width."
  [width]
  (case width
    :width/full  [:width-full]
    :width/equal [:equal]
    nil))


(defn width->root-style
  "`:width/full` — stretch to parent; N equal columns when option-count known.
   Skipped for `:density/compact` (flex-wrap owns layout)."
  [width option-count density]
  (when (and (= width :width/full)
             (not= density :density/compact))
    (cond-> {:width     "100%"
             :min-width "0"
             :max-width "100%"}
      (pos? (or option-count 0))
      (assoc :grid-template-columns
             (str "repeat(" option-count ", minmax(0, 1fr))")))))


(defn gap->root-style
  "`:comp/gap` — `:gap/nogap` or integer px between pills."
  [gap]
  (cond
    (= gap :gap/nogap) {:--comp-gap "0px" :gap "0px"}
    (integer? gap)     (let [px (str gap "px")]
                         {:--comp-gap px :gap px})
    :else              nil))


(defn root-attrs
  "Root grid attrs for select-multi-mk1 (mods + optional gap / width / density)."
  [{:comp/keys [gap width density mods options]}]
  (let [mods (into (or mods [])
                   (concat (gap->root-mods gap)
                           (width->root-mods width)
                           (density->root-mods density)))
        style (merge (gap->root-style gap)
                     (width->root-style width (count options) density))]
    (cond-> (bem/bem :select-multi-mk1 mods)
      (seq style) (assoc :style style))))


(defn on-change-internal
  [value-parse on-change on-change--value atom:val react-evt]
  #?(:cljs
     (let [target (^js .-target react-evt)
           val-raw (not-empty (^js .-value target))
           checked? (^js .-checked target)
           val-parsed (value-parse val-raw)
           new-val (swap! atom:val (if checked? conj disj) val-parsed)
           e #:evt{:type   :event-types/change
                   :value  new-val
                   :target target}]
       (when on-change
         (on-change e))
       (when on-change--value
         (on-change--value new-val)))))


(defn face-simple
  [{input-name :comp/name
    :keys [:comp/css-class :comp/mods]
    :comp/keys
    [on-change on-change--value
     val-parse val-format
     appearance
     options value
     id-base ; prefix for the ids, when a page holds two
     gap
     width]
    :as opts}
   atom:val]
  (let [vals-set @atom:val]

    [:div
     (root-attrs (assoc opts :comp/mods mods))
     (for [item options]
       (let [id-str          (val-format (:option/value item))
             item-id         (str id-base "multi-select-" id-str)
             item-name       (str input-name "[" id-str "]")
             on-item-change* #?(:cljs (rc/partial on-change-internal val-parse on-change on-change--value atom:val)
                                :clj nil)]

         ^{:key id-str}
         [:div (bem/bem :select-multi-mk1__item mods)
          [:input.select-multi-mk1__item__input
           (cond->
             {:type    "checkbox"
              :id      item-id
              :name    item-name
              :checked (contains? vals-set (:option/value item))
              :value   id-str}
             on-item-change* (assoc :on-change on-item-change*))]
          [:label
           {:for   item-id
            :class (bem/join (str "select-multi-mk1__item__label " (or css-class ""))
                             (bem/bem-str :select-multi-mk1__item__label mods)
                             (bem/bem-str :button [appearance]))}
           (:option/label item)]]))]))


(defn face
  "Note that value is a set.
   Optional `:comp/gap` — `:gap/nogap` or integer px between pills.
   Optional `:comp/width` — `:width/full` fills parent control column;
   `:width/equal` equal columns hugging the widest label.
   Optional `:comp/density` — `:density/compact` wraps as small chips."
  [{input-name :comp/name
    :comp/keys
    [on-change on-change--value
     options
     value]  ; set
    :as opts}]
  (let [value (or value #{})
        atom:val #?(:cljs (rc/atom value) :clj (atom value))
        val-format (ui.f/options->format options)
        val-parse (ui.f/options->transform options)
        opts (assoc opts :comp/val-parse val-parse
                         :comp/val-format val-format)]

    (fn []
      ^{:key (str @atom:val)}
      [face-simple opts atom:val])))

