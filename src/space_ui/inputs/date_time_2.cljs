(ns space-ui.inputs.date-time-2
  "A box with date and time inputs.
   And Save and Cancel buttons"
  (:require ["../util/feature-detect" :refer [isDateSupported isTimeSupported]]
            [space-ui.comp-attrs :as cfa]
            [space-ui.util.functions :as f]
            [garden.core :as garden]
            [reagent.core :as rc]
            [goog.string :as gs]
            [space-ui.inputs.text :as inputs.text]
            [space-ui.style.constants :as sc]
            [space-ui.tiny.btn :as btn]))


(def locales
  {:locale/en-us
   {::msg-date                    "date"
    ::msg-time                    "time"
    ::msg-save                    "Save"
    ::msg-cancel                  "Cancel"
    ::msg-date-format             "YYYY-MM-DD"
    ::msg-date-format-description "Date like 2024-05-14"
    ::msg-day-format              "HH:mm"
    ::msg-day-format-description  "24hr time like 16:20 or 03:01"}

   :locale/ru
   {::msg-date                    "дата"
    ::msg-time                    "время"
    ::msg-save                    "Так"
    ::msg-cancel                  "Нет"
    ::msg-date-format             "ГГГГ-ММ-ДД"
    ::msg-date-format-description "Дата вида 2024-05-14"
    ::msg-day-format              "ЧЧ:мм"
    ::msg-day-format-description  "24ч формат вида 16:20 или 03:01"}})


(def date-supported? (isDateSupported))
(def time-supported? (isTimeSupported))


(def style-rules
  (list
    btn/style-rules
    [:.space-ui-date-time-2__cols
     {:grid-template-columns "48px auto"
      :place-items "stretch"
      :text-align :right
      :width (sc/d-step-x-px 22)}]

    [:.space-ui-date-time-2
     {:width :min-content}
     [:&__row
      [:&__input
       {:width    (sc/d-step-x-px 14)
        :padding-inline-end  (sc/d-step-x-px 3)
        :text-align :right
        :position :relative}

       ["&::-webkit-calendar-picker-indicator"
        {:position :absolute
         :left     (sc/d-step-x-px 12)
         :top      0
         :width    :100%
         :height   :100%
         :margin   0
         :padding  0
         :cursor   :pointer}]]]]))


(defn ld-str [^js/Date d]
  (try
    (if-not d
      ""
      (str "" (.getFullYear d)
           "-" (gs/padNumber (inc (.getMonth d)) 2)
           "-" (gs/padNumber (.getDate d) 2)))
    (catch js/Error e
      (def e1 e))))


(defn lt-str [^js/Date d]
  (if-not d
    ""
    (str "" (gs/padNumber (.getHours d) 2)
         ":" (gs/padNumber (.getMinutes d) 2))))

(defn conform-date-val [v]
  v)
(defn conform-time-val [v]
  v)

(def ^:dynamic parse-date-or-nil
  (fn [v timezone]
    (try
      (js/Date. v)
      (catch js/Error e
        (prn ::failed-to-parse-date v)))))


(defn face
  "opt
   :comp/css-class-input classes for the fields, e.g. UIv4's input classes
   :comp/btn-cta, :comp/btn-plain components for Save and Cancel, called with
                   the :btn/* map; space-ui's own by default"
  [{^string label   :comp/label
    ^js/Date value  :comp/value
    locale          :comp/locale
    autofocus-date? :comp/autofocus-date?
    autofocus-time? :comp/autofocus-time?
    on-change-v     :comp/on-change--value
    on-submit       :comp/on-submit
    on-cancel       :comp/on-cancel
    css-class-input :comp/css-class-input
    btn-cta         :comp/btn-cta
    btn-plain       :comp/btn-plain
    id-base         :comp/id-base}]
  (assert (or (nil? value) (instance? js/Date value)) (str "value must be a date here, got " (type value))) ;todo
  (let [bundle            (f/get-bundle locales locale)
        [dv tv] [(ld-str value) (lt-str value)]
        atom:date-str     (rc/atom dv)
        atom:time-str     (rc/atom tv)
        atom:timezone-str (rc/atom "")
        input-class       (cond-> "space-ui-date-time-2__row__input"
                            css-class-input (str " " css-class-input))
        date-id           (str id-base "__date")
        time-id           (str id-base "__time")

        -form-date-or-nil
        (fn []
          (let [vd @atom:date-str
                vt (or (not-empty @atom:time-str) "00:00")]
            (when (not-empty vd)
              (let [v (str vd "T" vt)]
                (parse-date-or-nil v @atom:timezone-str)))))

        -on-submit #(on-submit (-form-date-or-nil))

        -on-change
        (fn []
          (when-let [new-date (-form-date-or-nil)]
            (prn ::date-time new-date)
            (if on-change-v
              (on-change-v new-date))))

        on-input__date--text
        (fn [v]
          (reset! atom:date-str (conform-date-val v))
          (-on-change))

        on-input__date
        (fn [v]
          (reset! atom:date-str v)
          (-on-change))

        -on-time-commit -on-submit
        -on-date-commit -on-submit

        on-input__time--text
        (fn [v]
          (reset! atom:time-str (conform-time-val v))
          (-on-change))

        on-input__time
        (fn [v]
          (reset! atom:time-str v)
          (-on-change))]

    (fn []
      [:div.space-ui-date-time-2.g-grid-rows.g-gap2
       (cfa/data 'space-ui.inputs.date-time-2/face {})

       ; Date
       [:div.space-ui-date-time-2__row.g-grid-rows.g-gap1
        (if label
          [:label.g-margin-bottom-1 [:strong label]])
        [:div.g-grid-cols-compact.g-gap2.space-ui-date-time-2__cols
         [:label.space-ui-date-time-2__row__label
          {:for date-id} (::msg-date bundle)]

         [inputs.text/face
          {:comp/id               date-id
           :comp/css-class        input-class
           :comp/input-type       (if date-supported? :input.type/date :input.type/text)
           :comp/appearance       :appearance/transparent
           :comp/value            dv
           :comp/autofocus?       autofocus-date?
           :comp/placeholder      (if-not date-supported? (::msg-date-format bundle))
           :comp/intents          {:intents/commit -on-date-commit}
           :comp/on-change--value (if time-supported?
                                    on-input__date
                                    on-input__date--text)}]]

        (if-not date-supported?
          [:div.g-hint (::msg-date-format-description bundle)])]


       ; Time
       [:div.space-ui-date-time-2__row.g-grid-rows.g-gap1
        [:div.g-grid-cols-compact.g-gap2.space-ui-date-time-2__cols
         [:label.space-ui-date-time-2__row__label
          {:for time-id} (::msg-time bundle)]

         [inputs.text/face
          {:comp/id               time-id
           :comp/css-class        input-class
           :comp/input-type       (if time-supported? :input.type/time :input.type/text)
           :comp/appearance       :appearance/transparent
           :comp/value            tv
           :comp/autofocus?       autofocus-time?
           :comp/placeholder      (if-not time-supported? (::msg-day-format bundle))
           :comp/intents          {:intents/commit -on-time-commit}
           :comp/on-change--value (if time-supported?
                                    on-input__time
                                    on-input__time--text)}]]

        (if-not time-supported?
          [:div.g-hint (::msg-day-format-description bundle)])

        (if on-submit
          [:div.g-gap2.g-margin-top-1.g-grid-cols.g-grid-cols--space-between
           [(or btn-cta btn/cta-blue)
            {:btn/label    (::msg-save bundle)
             :btn/on-click -on-submit}]
           [(or btn-plain btn/btn)
            (cond-> {:btn/label    (::msg-cancel bundle)
                     :btn/on-click on-cancel}
              ;; the ink of the page; a button of the caller's has the ink of its pane
              (not btn-plain) (assoc :btn/css-class :g-colorscheme-text))]])]])))




(defn ^:dev/card? dev-card1 [ctx]
  (let [atom:value (rc/atom #inst "2021-01-01T22:00:00+03:00")
        atom:value2 (rc/atom nil)]
    {:dev/card?         true
     :dev.card/label    "Date and Time"
     :dev.card/gradient  "linear-gradient(to right, hsl(338, 59%, 40%), hsl(6, 58%, 37%))"
     :dev.card/category :dev.card.category/inputs
     :dev.card/style-fn (fn [] [:style (garden/css style-rules)])
     :dev.card/face
                        (fn []
                          [:div.g-grid-rows.g-gap3
                           [:div.g-pane.g-pad-2.g-width-min
                            [face {:comp/on-change--value #(reset! atom:value %)
                                   :comp/id-base          "task-3-date-time"
                                   :comp/value            @atom:value}]
                            [:br] [:br]
                            [:span "result: " (str @atom:value)]]

                           [:div.g-pane.g-pad-2.g-width-min
                            [face {:comp/on-change--value #(reset! atom:value2 %)
                                   :comp/id-base          "task-4-date-time"
                                   :comp/value            @atom:value2}]
                            [:br] [:br]
                            [:span "result: " (str @atom:value2)]]])}))
