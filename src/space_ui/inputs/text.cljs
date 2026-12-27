(ns space-ui.inputs.text
  "Text input supporting various :type attr values

  On change emits value evt
  {:evt/value v, :evt/target t}

  Supports validation (async only) via validate function"
  (:require [garden.stylesheet :as gs]
            [reagent.core :as rc]
            [space-ui.bem :as bem]
            [space-ui.comp-attrs :as cfa]
            [space-ui.primitives :as prim]
            [space-ui.style.constants :as sc]
            [space-ui.ui-logic.user-intents :as user-intents]
            [space-ui.util.functions :as f]
            [space-ui.util.dom :as dom]))

:input.type/email
:input.type/password
:input.type/text
:input.type/textarea
:input.type/time
:input.type/date
:input.type/number

(defn- -data-attrs-mapper [[k v]]
  (vector (str "data-" (name k)) v))

(defn render-data-attrs [hmap]
  (into {} (map -data-attrs-mapper hmap)))

(defn autofill-fix-text
  "Fixes autofill text"
  [attrs]
  ; autofill background color can be set with &:-webkit-autofill {box-shadow inset}
  [".space-ui-input:-webkit-autofill::first-line"
   attrs])

(defn fix-placeholder [attrs]
  [".space-ui-input::placeholder"
   attrs])


(def style-rules
  (list
    [:.space-ui-input
     {:width          :100%
      :outline        :none
      :font-size      :1em
      :font-weight    :inherit
      :letter-spacing :inherit
      :background     :none
      :border         :none
      :min-height     :1em
      :min-width      :1.5rem
      :color          :inherit
      :text-overflow  :ellipsis}

     [:&--textarea
      "&[type=text]:empty"
      "&[type=password]:empty"
      "&[type=number]:empty"
      "&[type=email]:empty"
      {:min-width :220px}
      ["&::before"
       {:content "attr(placeholder)"}]]
     ["&[type=number]:empty"
      {:min-width :40px}]
     ["&::placeholder"
      {:color "hsl(0, 0%, 65%)"}]


     [:&--text-on-pane-v1
      :&--blue-on-white
      {:height        :100%
       :border-radius "2px 2px 0 0"
       :padding       "4px"
       :border-bottom "1px solid #aaa"
       :background    sc/color:bg:input-on-pane:base}
      [:&:focus
       {:background sc/color:bg:input-on-pane:focus}]]

     [:&--textarea
      {:height :initial}]

     [:&--blue-on-white
      {:background sc/color:bg:input-on-pane--blue}
      [:&:focus
       {:background sc/color:bg:input-on-pane--blue:focus}]]

     [:&--mobile-expand
      (gs/at-media sc/mq:lt-ipad--portrait
        [:& {:min-width "100% !important"}])]]

    (autofill-fix-text
      {:font-size :1em})))


:appearance/transparent
:appearance/text-on-pane-v1
:appearance/blue-on-white
:appearance/v2-light
:appearance/v2-dark


(def class:base "space-ui-input")


(defn face
  [{:comp/keys
    [^string placeholder
     value
     value-type
     id
     css-class
     mods
     ^boolean unescape ; should the text be html unescaped?
     ^boolean disabled?
     ^boolean autofocus?
     ^boolean required?
     ^IMap attrs ; map with other input attributes
     ^IMap data  ; map with data attributes
     ^keyword input-type
     ^keyword appearance
     ^IMap intents

     ^IFn validate ; async validation (fn [parsed-value on-validated])
     ; on-validated (fn [:err/code value]) if no err – then pass nil as err-code
     ; if validate is supplied – on-change will be called only after validate called on-validated with nil
     ; as in (on-validated nil) or (on-validated)

     ^IFn on-change
     ^IFn on-change--value
     ^IFn parse-fn
     ^IFn format-fn ; will override unescape if defined
     ^IFn on-change-complete
     ^IFn on-intent
     ^IFn on-key-down
     ^IFn process-paste]
    :as opts}]

  (let [format-fn
        (cond
          format-fn format-fn
          unescape dom/html-decode->text
          (= :value-type/vec-of-int value-type) f/format-csv
          :else identity)

        atom:node  (rc/atom nil)
        atom:val   (rc/atom (format-fn value))
        ;; as in text-controlled: the caller's :ref is told, never replaces ours
        attrs-ref (:ref attrs)
        set-node! (fn [node]
                    (reset! atom:node node)
                    (when attrs-ref (attrs-ref node)))

        parse-fn
        (cond
          parse-fn parse-fn
          (= :value-type/int value-type) f/parse-int-or-nil
          (= :value-type/vec-of-int value-type) f/parse-int-csv
          (= :value-type/float value-type) js/parseFloat
          (= :input.type/number input-type) f/parse-int-or-nil
          :else identity)

        get-cur-value #(some-> @atom:node .-value parse-fn)

        get-value-evt (fn [] {:evt/value (get-cur-value) :evt/target @atom:node})

        on-key-down
        (cond
          intents (rc/partial user-intents/handle-intent-with-intents-map intents)
          on-intent #(some-> % user-intents/key-down-evt->intent-evt on-intent)
          on-key-down on-key-down
          :else identity)

        on-focus-internal (fn [])

        on-blur-internal
         (fn [evt]
           (if on-change-complete
             (on-change-complete (get-value-evt))))

        on-input--main
        (fn [evt]
          (let [e (get-value-evt)
                v (:evt/value e)]
            (when (not= v @atom:val)
              (reset! atom:val v)
              (if on-change
                (on-change e))
              (if on-change--value
                (on-change--value v)))))

        on-input--validated
        (fn [err-status value]
          (if-not err-status
            (let [e (-> (get-value-evt) (assoc :evt/value value))]
              (when (not= value @atom:val)
                (reset! atom:val value)
                (if on-change
                  (on-change e))
                (if on-change--value
                  (on-change--value value))))))

        on-input
        (if validate
          (fn [^js evt]
            (validate (get-cur-value) on-input--validated))
          on-input--main)

        on-paste-internal--main
        (if on-change
          (fn [evt]
            (let [cur-v (get-cur-value)]
              (when (not= cur-v @atom:val)
                (let [paste-processed (if process-paste
                                        (process-paste cur-v)
                                        cur-v)]
                  (on-change {:evt/value  paste-processed
                              :evt/target @atom:node}))))))

        on-paste-internal
        (if validate
          (fn [^js evt]
            (validate (get-cur-value) on-paste-internal--main))
          on-paste-internal--main)

        appearance (or appearance :appearance/text-on-pane-v1)]

    (rc/create-class
      {:display-name "SpaceUI_Inputs_Text"

       :should-component-update
       (fn [this cur-argv [f id next-props :as next-argv]]
         (and (not= @atom:node js/document.activeElement)
              (not= (get-cur-value) (:evt/value next-props))))

       ;; the node keeps its own value; one that came from elsewhere is put into it,
       ;; but not under the hands of the person typing
       :component-did-update
       (fn [this [_ prev-props]]
         (let [value (:comp/value (second (rc/argv this)))
               node  @atom:node]
           (when (and node
                      (not= value (:comp/value prev-props))
                      (not= node js/document.activeElement))
             (let [text (format-fn value)]
               (reset! atom:val text)
               (set! (.-value node) (str text))))))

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
               textarea?  (= :input.type/textarea input-type)
               input-tag  (if textarea? :textarea :input)
               data-attrs (render-data-attrs data)
               appearance (or appearance :appearance/text-on-pane-v1)
               css-class  (cond-> (bem/bem-str class:base mods input-type appearance)
                            css-class (str " " (name css-class)))]

           [input-tag
            (cfa/data 'space-ui.inputs.text/face
                      (cond->
                        {:id           id-str
                         :placeholder  placeholder
                         :class        css-class
                         :tabIndex     0
                         :ref          set-node!
                         :autoFocus    autofocus?
                         :spellCheck   "false"
                         :required     required?
                         :disabled     disabled?
                         :name         input-name
                         :type         input-type
                         :on-paste     on-paste-internal
                         :on-input     on-input
                         :on-key-down  on-key-down
                         :on-focus     on-focus-internal
                         :defaultValue -val
                         :on-blur      on-blur-internal}

                        textarea? (assoc :rows 2)
                        attrs (f/assign (dissoc attrs :ref))
                        data-attrs (f/assign data-attrs)))]))})))

