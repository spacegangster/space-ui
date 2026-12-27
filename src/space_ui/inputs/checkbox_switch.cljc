(ns space-ui.inputs.checkbox-switch
  "Checkbox, that submits boolean values

  On change emits value evt
  {:value ^boolean v, :target t}"
  (:require #?(:cljs [reagent.core :as rc])
            [space-ui.comp-attrs :as cfa]
            [space-ui.primitives :as prim]
            [space-ui.style.constants :as sc]
            [space-ui.util.functions :as f]))


(defn- -data-attrs-mapper [[k v]]
  (vector (str "data-" (name k)) v))

(defn render-data-attrs [hmap]
  (into {} (map -data-attrs-mapper hmap)))


;; Track / knob colours (HSL maps — compile via prim/walk-compile-hsls at CSS emit).
(def ^:private bg-track {:h 40, :s 20, :l 8, :a 0.44})
;; Off thumb: ~15% less dark than L22 / prior L25, solid opacity
(def ^:private bg-knob  {:h 40, :s 5, :l 34, :a 0.98})
;; On thumb: soft white (matches slim essay specimen)
(def ^:private bg-knob-on {:h 40, :s 10, :l 92, :a 0.96})
(def ^:private bg-on
  "linear-gradient(150deg, lch(79 92.72 136.86 / 0.55), lch(71 69.72 136.86 / 0.75))")


(def style-rules
  (list
    [:.space-ui-switch
     {:position      :relative
      :appearance    :none
      :width         (sc/d-step-x-px 7)
      :height        (sc/d-step-x-px 4)
      :border-radius :40px
      :background    bg-track
      :cursor        :pointer
      :transition    "background 0.15s ease-in-out"}
     ["&::after"
      {:display       :block
       :content       "' '"
       :position      :absolute
       :top           :3.4px
       :left          :4px
       :border-radius :40px
       :width         (sc/d-step-x-px 3)
       :height        (sc/d-step-x-px 3)
       :background    bg-knob
       :transition    "all 0.15s ease-in-out"}]
     ["&:checked"
      {:background bg-on}]
     ["&:checked::after"
      {:transform  (prim/translate-x "93%")
       :background bg-knob-on}]]))



#?(:cljs
(defn face
  [{input-name :comp/name
    :comp/keys
    [value
     id
     css-class
     ^boolean autofocus?
     ^boolean disabled?
     ^boolean required?
     ^IMap attrs                                            ; map with other input attributes
     ^IMap data                                             ; map with data attributes
     ^IFn on-change
     ^IFn on-change--value
     ^IFn on-change-complete]
    :as        opts}]
  (let [atom:node         (rc/atom nil)
        set-node!         #(reset! atom:node %)

        atom:val          (rc/atom value)
        get-cur-value     #(some-> @atom:node .-checked)
        get-value-evt     (fn [] {:evt/value (get-cur-value) :evt/target @atom:node})
        on-focus-internal (fn [])

        on-change-internal
        (fn [react-evt]
          (let [e (get-value-evt)
                v (:evt/value e)]
            (when (not= v @atom:val)
              (reset! atom:val v)
              (if on-change-complete
                (on-change-complete e)
                (do
                  (if on-change--value
                    (on-change--value v))
                  (if on-change
                    (on-change e)))))))

        on-blur-internal
        (fn [evt]
          (if on-change-complete
            (on-change-complete (get-value-evt))))]

    (rc/create-class
      {:display-name "SpaceUI_Inputs_Checkbox"

       :should-component-update
       (fn [this cur-argv [f id next-props :as next-argv]]
         (and (not= @atom:node js/document.activeElement)
              (not= (get-cur-value) (:evt/value next-props))))

       ;; the node keeps its own value; one that came from elsewhere is put into it,
       ;; but not under the hands of the person using it
       :component-did-update
       (fn [this [_ prev-props]]
         (let [value (:comp/value (second (rc/argv this)))
               node  @atom:node]
           (when (and node
                      (not= value (:comp/value prev-props))
                      (not= node js/document.activeElement))
             (reset! atom:val value)
             (set! (.-checked node) (boolean value)))))

       :reagent-render
       (fn [{input-name :comp/name
             :comp/keys
             [^string placeholder
              value
              id
              css-class
              ^boolean disabled?
              ^boolean required?
              ^IMap attrs                                   ; map with other input attributes
              ^IMap data                                    ; map with data attributes
              ^keyword input-type]
             :as        opts}]                              ;; remember to repeat parameters
         (let [id-str     (if (keyword? id) (name id) (str id))
               -val       @atom:val
               data-attrs (render-data-attrs data)]
           [:input.space-ui-switch
            (cfa/data 'space-ui.inputs.checkbox-switch/face
                      (cond->
              {:id             id-str
               :placeholder    placeholder
               :class          (if css-class (name css-class))
               :tabIndex       0
               :ref            set-node!
               :autoFocus      autofocus?
               :spellCheck     "false"
               :required       required?
               :disabled       disabled?
               :name           input-name
               :type           "checkbox"
               :on-change      on-change-internal
               :on-focus       on-focus-internal
               :on-blur        on-blur-internal
               :defaultChecked -val}

              attrs (f/assign attrs)
              data-attrs (f/assign data-attrs)))]))}))))
