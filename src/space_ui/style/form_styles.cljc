(ns space-ui.style.form-styles
  "Reusable form layout classes for the UI v4 system.
   Covers: form panel shell, form headers, section titles,
   field rows with label + input + validation tip."
  (:require [space-ui.style.color-core :as cc]
            [space-ui.style.font-config :as fonts]
            [space-ui.style.spacings :as spacings]
            [space-ui.primitives :as prim]
            [space-ui.style.constants :as sc]))


(def style-rules
  (list

    ;; Form panel shell — header / body / footer
    [:.ui-v4-form
     {:background    (prim/hsl-str cc/hsl-input-bg--dark-)
      :border-radius :8px
      :overflow      :hidden}]

    [:.ui-v4-form__header
     {:padding       (sc/d-step-x-px 3 4)
      :display       :grid
      :gap           spacings/gap:tight-px
      :border-bottom (str "1px solid " (prim/hsl-str cc/hsl-input-border))}]

    [:.ui-v4-form__header--compact
     {:padding (sc/d-step-x-px 2 3)}]

    [:.ui-v4-form__body
     {:padding (sc/d-step-x-px 3 4)
      :display :grid
      :gap     spacings/gap:section-px}]

    [:.ui-v4-form__body--compact
     {:padding (sc/d-step-x-px 2 3)
      :gap     spacings/gap:related-px}]

    [:.ui-v4-form__footer
     {:padding         (sc/d-step-x-px 2 4)
      :border-top      (str "1px solid " (prim/hsl-str cc/hsl-input-border))
      :display         :flex
      :gap             spacings/gap:section-px
      :justify-content :flex-end}]


    ;; Form header title — large heading for form panels
    [:.ui-v4-form__title
     fonts/type:heading-lg]

    ;; Form header title — compact variant for cards
    [:.ui-v4-form__title--sm
     fonts/type:heading-sm]

    ;; Form header caption — description below the title
    [:.ui-v4-form__caption
     fonts/type:caption
     {:color (prim/hsl-str cc/hsl-input-hint)}]


    ;; Section title within a form body
    [:.ui-v4-form__section-title
     fonts/type:heading-sm
     {:padding-bottom spacings/gap:tight-px
      :border-bottom  (str "1px solid " (prim/hsl-str cc/hsl-input-border))}]


    ;; Field group — vertical stack of fields
    [:.ui-v4-form__fields
     {:display :grid
      :gap     spacings/gap:related-px}]


    ;; Field row — horizontal label + (input + tip) layout
    [:.ui-v4-form__field-row
     {:display               :grid
      :grid-template-columns "0.36fr 0.64fr"
      :gap                   spacings/gap:related-px
      :align-items           :start}]

    ;; Vertical stack for input + tip inside a field row
    [:.ui-v4-form__field-input-col
     {:display :grid
      :gap     (:gap fonts/primitive:form-field)}]


    ;; Field label — right-aligned, sits beside the input
    [:.ui-v4-form__label
     fonts/type:label
     {:color       (prim/hsl-str cc/hsl-input-hint)
      :text-align  :right
      :padding-top "10px"}]


    ;; Validation tip — always reserves its min-height to prevent layout shift
    [:.ui-v4-form__tip
     fonts/type:caption
     {:min-height (:tip-min-height fonts/primitive:form-field)
      :color      :transparent
      :display    :flex
      :align-items :flex-start}]

    [:.ui-v4-form__tip--visible
     {:color (prim/hsl-str cc/hsl-input-hint)}]

    [:.ui-v4-form__tip--error
     {:color (prim/hsl-str cc/hsl-state-error-text)}]


    ;; Input error modifier (extends .ui-v4-input)
    [:.ui-v4-input--error
     {:border-color (prim/hsl-str cc/hsl-state-error-border)}]

    ;; Text input overflow (long values shouldn't stretch the container)
    [:.ui-v4-input--text
     {:overflow :hidden}]

    ;; Textarea variant (extends .ui-v4-input)
    [:.ui-v4-input--textarea
     {:height     :auto
      :min-height "80px"
      :resize     :vertical}]


    ;; Form controls row (reuses button classes, just layout)
    [:.ui-v4-form__controls
     {:display         :flex
      :gap             spacings/gap:section-px
      :justify-content :flex-end}]))
