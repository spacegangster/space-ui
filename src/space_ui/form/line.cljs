(ns space-ui.form.line
  "Displays line with label and input.

   Layouts:
   - mobile (narrower than 500px) – label on top, input at the bottom
   - desktop (wider than 500px) – label on the left, input on the right

   Supports async validation with status reporting"
  (:require [clojure.string :as str]
            [garden.stylesheet :as gs]
            [space-ui.style.mixins :as mixins]
            [space-ui.style.constants :as sc]
            [space-ui.bem :as vu]
            [space-ui.primitives :as prim]
            [space-ui.inputs.text :as input]
            [space-ui.inputs.select :as inputs.select]
            [space-ui.inputs.select-multiple :as inputs.select-multi]
            [space-ui.inputs.checkbox-boolean :as checkbox]
            [space-ui.inputs.checkbox-switch :as switch]
            [space-ui.bem :as bem]
            [space-ui.comp-attrs :as cfa]
            [reagent.core :as rc]))


(def style-rules
  [:.line
   {:display       :grid
    :grid-template "'label control' auto / 0.4fr 0.6fr"
    :grid-gap      (sc/d-step-x-px 1)
    :place-items   "center stretch"
    :width         :100%
    :height        :100%}

   [:&--hinted
    {:grid-template
     (prim/grid-template
       ["label control" :auto]
       ["hint hint" :auto]
       [:0.4fr :0.6fr])}]

   [:&--auto-cols
    {:grid-template-columns "auto auto"
     :grid-auto-columns :auto}]

   [:&--input-only
    {:grid-template "'control' auto / auto"}
    [:&.line--hinted
     {:grid-template
      (prim/grid-template
        ["control" :auto]
        ["hint" :auto]
        [:auto])}]]

   [:&--textarea
    {:min-height (sc/d-step-x-px 6)}]

   [:&--compact
    {:grid-template (prim/grid-template
                      ["label control" :auto]
                      [:max-content :min-content])}]

   [:&--checkbox
    {:grid-template (prim/grid-template
                      ["control label" :auto]
                      [:18px :auto])}]
   [:&--checkbox.line--hinted
    {:grid-template (prim/grid-template
                      ["control label" :auto]
                      ["hint hint" :auto]
                      [:18px :auto])}]

   (gs/at-media sc/mq:lt-ipad--portrait
     [:&--wrap-mobile
      {:display :grid
       :grid-template
       (prim/grid-template
          ["label" :auto]
          ["control" :auto]
          [:auto])}]
     [:&--wrap-mobile.line--hinted
      {:grid-template
       (prim/grid-template
         ["label" :auto]
         ["control" :auto]
         ["hint" :auto]
         [:auto])}])

   [:&__label
    {:grid-area      :label
     :letter-spacing :0.03em
     :place-self     "center start"}
    {:min-width :100px}
    ;; maybe you'll need to compensate validation status height later
    [:&--textarea
     {:place-self :start}]]

   [:&__control
    {:grid-area  :control
     :place-self "stretch"}
    {:min-width :10px}
    ["> .contenteditable"
     mixins/placeholded]

    [:&__status
     {:height        :16px
      :font-size     :12px
      :line-height   1.2
      :overflow      :hidden
      :tex-overflow :ellipsis}]

    [:&--checkbox
     {:height     :18px
      :position   :relative
      :place-self "center stretch"
      :top        :2px}]
    [:&--checkbox-switch
     {:align-self   :stretch
      :justify-self :stretch
      :display      :grid
      :min-width    :10px
      :width        :max-content
      :align-items  :center}]

    [:&--select
     {:min-width :100px}]

    [:&--select-multi
     {:display          :inline-grid
      :place-self       "center start"
      :justify-items    :start
      :justify-content  :start
      :width            :max-content
      :align-items      :center}]

    ;; After --select-multi so both classes on one node prefer stretch.
    [:&--width-full
     {:display          :grid
      :width            :100%
      :min-width        0
      :max-width        :100%
      :place-self       "center stretch"
      :justify-items    :stretch
      :justify-content  :stretch
      :align-items      :center}]

    [:&--color
     #_{:display               :inline-grid
        :place-self            "center start"
        :grid-template-columns "auto auto"
        :grid-gap              (sc/d-step-x-px 0.5)}
     {:display :block
      :place-self "stretch"}]]

   [:&__hint
    {:grid-area  :hint
     :margin-top :0.5rem
     :color sc/color-text--placeholders}
    [:&--sticky
     {:margin-top 0}]
    [:&--right
     {:text-align :right}]]])


(def controls
  {:input.type/text            input/face
   :input.type/textarea        input/face
   :input.type/email           input/face
   :input.type/checkbox        checkbox/face
   :input.type/checkbox-switch switch/face
   :input.type/password        input/face
   :input.type/select          inputs.select/face
   :input.type/select-wrapped  inputs.select/face
   :input.type/select-multi    inputs.select-multi/face
   :input.type/color           input/face})


(def wide-input?
  #{:input.type/password :input.type/text :input.type/email
    :input.type/select :input.type/select-multi :input.type/select-wrapped})

(def select-types-set
  #{:input.type/select :input.type/select-multi :input.type/select-wrapped})

(defn- render-line
  [atom:err
   {input-name :comp/name
     :comp/keys
     [on-blur on-blur-capture on-reset
      ^IFn on-change           ; (fn [{:evt/keys [value target]}])
      ^IFn on-change-complete  ; (fn [{:evt/keys [value target]}])
      ^IFn on-change--value    ; (fn [value])
      ^IFn process-paste
      ^IFn validate
      ^string id
      ^string css-class ; this class will be installed on the line itself
      ^string css-class-input ; this class will be installed on the line input
      label ; string or hiccup block
      ^keyword appearance
      ^string placeholder
      ^boolean read-only?
      ^boolean required?
      ^boolean wrapped?
      ^boolean no-wrap?
      ^IMap input-attrs
      value
      options
      prepared-control
      input-mods
      hint hint-right
      ^keyword input-type
      gap
      width]}]
  (let [input-type       (or input-type :input.type/text)
        input-name       (or input-name id)
        use-value-key?   (not (#{:input.type/color} input-type))
        control-first?   (#{:input.type/checkbox} input-type)
        wrap-mobile?     (and (not no-wrap?) (wide-input? input-type))
        select?          (select-types-set input-type)
        label-elem       [:div (bem/bem :line__label input-type
                                        (if validate "compensate-validation"))
                          label]
        -on-validate-err (fn [err value] (reset! atom:err [err value]))
        validate-local   (fn [value on-validated]
                           (validate value
                                     (fn [err val]
                                       (if err
                                         (-on-validate-err err val)
                                         (do
                                           (reset! atom:err nil)
                                           (on-validated err val))))))
        default-control  (if (not prepared-control)
                           (if-let [c (get controls input-type)]
                             c
                             (js/console.error "Control not found for " (str input-type))))

        final-compiled-control
        (or prepared-control
            (if default-control
              [default-control
               (cond->
                 {:comp/value              value
                  :comp/id                 id
                  :comp/disabled?          read-only?
                  :comp/required?          required?
                  :comp/input-type         input-type
                  :comp/mods               input-mods
                  :comp/placeholder        placeholder
                  :comp/appearance         appearance
                  :comp/css-class          css-class-input
                  :comp/process-paste      process-paste
                  :comp/on-change          on-change
                  :comp/on-validation-err  -on-validate-err
                  :comp/on-change--value   on-change--value
                  :comp/on-change-complete on-change-complete
                  :comp/name               input-name}
                 select? (assoc :comp/options options)
                 (some? gap) (assoc :comp/gap gap)
                 (some? width) (assoc :comp/width width)
                 wrapped? (assoc :comp/wrapped? wrapped?)
                 validate (assoc :comp/validate validate-local)
                 input-attrs (assoc :comp/attrs input-attrs))]))


        css-class-pre
        (str "line--" (name input-type)
             " " (if-not label "line--input-only")
             " " (if wrap-mobile? "line--wrap-mobile")
             " " (if (or hint hint-right) (str "line--hinted")))

        css-class (str (some-> css-class name) " " css-class-pre)

        ; a prepared control may take something other than an options map
        final-compiled-control (cond-> final-compiled-control
                                 (map? (get final-compiled-control 1))
                                 (update 1 assoc :comp/css-class css-class-input))
        control-elem
        (if-not (= :input.type/none input-type)
          [:div (vu/bem :line__control (name input-type)
                        (when (= width :width/full) :width-full))
           final-compiled-control

           (when validate
             [:div.line__control__status
              (if-let [[err val] @atom:err]
                (str "Can't take " val))])

           (when (and on-reset (not-empty value))
             [:button.line__reset
              {:title    (if-not label
                           "reset"
                           (str/join " " (cons "reset" (filter string? label))))
               :on-click on-reset} "x"])])]

    [:div.line
     (cfa/data 'space-ui.form.line/face
               {:class           css-class
                :on-blur-capture on-blur-capture
                :on-blur         on-blur
                :title           label})

     (if (and label (not control-first?))
       label-elem)

     ^{:key (if use-value-key? value id)}
     control-elem

     (if (and label control-first?)
       label-elem)

     (if hint
       [:div.line__hint hint])
     (if hint-right
       [:div (vu/bem :line__hint :right :sticky) hint-right])]))

(defn face
  "Displays line with label and input.

   Layouts:
   - mobile (narrower than 500px) – label on top, input at the bottom
   - desktop (wider than 500px) – label on the left, input on the right"
  [_opts]
  (let [atom:err (rc/atom nil)]
    ;; everything but the error is made of the options at hand: kept from the first
    ;; render, a value would never change on the screen
    (fn [opts]
      (render-line atom:err opts))))


