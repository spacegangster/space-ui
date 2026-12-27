(ns space-ui.inputs.radio-pill-group
  "Single-select pill group — same DOM/CSS as select-multi-mk1, radio inputs."
  (:require [space-ui.bem :as bem]
            [space-ui.comp-attrs :as cfa]
            [space-ui.inputs.select-multiple :as select-multi]))


(defn- value->str [v]
  (if (keyword? v)
    (subs (str v) 1)
    (str v)))


(defn face
  "Keys: :comp/name, :comp/value, :comp/options, :comp/on-change,
   :comp/css-class (on labels), :comp/mods (BEM mods for labels),
   :comp/gap — `:gap/nogap` or integer px between pills,
   :comp/width — `:width/full` fills the control column;
                 `:width/equal` equal columns hugging the widest label.
   :comp/density — `:density/compact` wraps as small chips (service / essay UI).
   Label classes match select-multi so chrome is identical."
  [{:comp/keys [name value options on-change css-class mods gap width density]
    :as _opts}]
  [:div
   (merge (select-multi/root-attrs {:comp/gap gap
                                    :comp/width width
                                    :comp/density density
                                    :comp/mods mods
                                    :comp/options options})
          (cfa/data 'space-ui.inputs.radio-pill-group/face {}))
   (for [{opt-val :option/value, opt-label :option/label} options]
     (let [val-str   (value->str opt-val)
           item-id   (str (or name "radio-pill") "-" val-str)
           label-cls (bem/join (str "select-multi-mk1__item__label " (or css-class ""))
                               (bem/bem-str :select-multi-mk1__item__label mods))]
       ^{:key val-str}
       [:div.select-multi-mk1__item
        [:input.select-multi-mk1__item__input
         {:type      "radio"
          :id        item-id
          :name      (str name)
          :value     val-str
          :checked   (= opt-val value)
          :on-change on-change}]
        [:label {:for item-id :class label-cls} opt-label]]))])
