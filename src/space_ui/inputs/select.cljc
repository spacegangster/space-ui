(ns space-ui.inputs.select
  #?(:cljs (:require [reagent.core :as rc]))
  (:require [space-ui.util.functions :as ui.f]
            [space-ui.style.constants :as sc]))


(def style-rules
  [:.space-ui-select
   {:font-size      :1em
    :font-weight    :inherit
    :letter-spacing :inherit
    ;:background     :none
    ;:border         :none
    :min-height     :1em
    :color          :inherit
    :border-radius  :3px
    :border-color   sc/color:border:input-on-pane}
   {:padding              :4px
    :padding-inline-start (sc/d-step-x-px 1)
    :max-width            :100%}])


;; Optional wrapper for inline/embedded usage.
;; Consumers can add styles for `.space-ui-select-wrapper` to control
;; background, borders, and add chevrons while keeping the native select.
(def style-rules-wrapped
  [:.space-ui-select-wrapper
   {:display      :inline-grid
    :align-items  :center
    :max-width    :100%}])


(defn- option
  [{:option/keys [value label]}]
  [:option {:value value} label])


(defn on-change-internal
  [value-parse on-change on-change--value react-evt]
  #?(:cljs
     (let [target     (^js .-target react-evt)
           val-raw    (not-empty (^js .-value target))
           val-parsed (value-parse val-raw)
           e          #:evt{:type   :event-types/change
                            :value  val-parsed
                            :target target}]
       (when on-change
         (on-change e))
       (when on-change--value
         (on-change--value val-parsed)))))


(defn face
  "Send :comp/default-value to use it as an autonomous form component.
   Send :comp/value to use it as a controlled component."
  [{field-name :comp/name
    :comp/keys
    [id
     value
     default-value
     options
     auto-focus?
     wrapped?
     on-change
     on-change--value
     css-class]
    ffn :comp.select/format-fn
    pfn :comp.select/parse-fn
    :as params}]
  (let [value-parse   (or pfn (ui.f/options->transform options))
        value-format  (or ffn (ui.f/options->format options))
        ;;
        use-dflt-val? (contains? params :comp/default-value)
        val-fmt       (if-not use-dflt-val? (value-format value))
        val-dflt-fmt  (if use-dflt-val? (value-format default-value))
        ;;
        on-change-internal1
        #?(:cljs (rc/partial on-change-internal value-parse on-change on-change--value)
           :clj       nil)]

    (cond->>
      [:select.space-ui-select
       (cond->
         {:id         id
          :auto-focus auto-focus?
          :name       field-name}
         (and (not use-dflt-val?) (some? value)) (assoc :value val-fmt)
         use-dflt-val? (assoc :default-value val-dflt-fmt)
         css-class (assoc :class css-class)
         on-change-internal1 (assoc :on-change on-change-internal1))

       (for [item options]
         (if-let [opt-group-items (:optgroup/items item)]

           ; w optgroup
           ^{:key (:optgroup/label item)}
           [:optgroup
            {:label (:optgroup/label item)}
            (for [item opt-group-items]
              ^{:key (:option/value item)}
              [option item])]

           ; simple options
           ^{:key (or (:option/value item) (:option/label item))}
           [option (update item :option/value value-format)]))]
      wrapped? (conj [:div.space-ui-select-wrapper]))))


;; Convenience wrapper: behaves like `face`, but always wrapped in
;; `.space-ui-select-wrapper` so it can be placed inline and styled
;; independently (e.g. same bg as surrounding controls, custom chevron).
(defn face-wrapped
  [opts]
  (face (assoc opts :comp/wrapped? true)))

(comment
  (face #:comp{:name "zone" :id "son"}))
