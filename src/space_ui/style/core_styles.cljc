(ns space-ui.style.core-styles
  (:require [space-ui.bem :as bem]
            [space-ui.primitives :as prim]
            [space-ui.inputs.checkbox-switch :as switch]
            [space-ui.inputs.select-multiple :as select-multi]
            [space-ui.style.spacings :as spacings]
            [space-ui.style.color-core :as cc]
            [space-ui.style.font-config :as fonts]
            [garden.stylesheet :as gs]
            [space-ui.style.constants :as sc]
            [space-ui.style.main-mixins :as mm]
            [space-ui.style.form-styles :as form-styles]))

;;; Border-radius tokens ;;;

(def radius:sm  {:border-radius :2px})
(def radius:md  {:border-radius :4px})
;; a task's checkbox and the small things pressed in its row; buttons and fields keep radius:md
(def radius:check {:border-radius :6px})
(def radius:lg  {:border-radius :8px})
(def radius:xl  {:border-radius :12px})

;;; Shadow tokens ;;;

(def mixin:shadow-pane
  {:box-shadow (str "0 4px 6px " (prim/hsl-str cc/hsl-pane-shadow))})

(def mixin:shadow-soft
  {:box-shadow (str "0 2px 2px -2px " (prim/hsl-str cc/hsl-shadow-medium))})

(def mixin:nice-yellow-btn
  {:background (prim/hsl-str cc/hsl-yellow-btn-bg)
   :color      (prim/hsl-str cc/hsl-yellow-btn-text)})


(def mixin:btn-border
  {:border (prim/border-solid cc/hsl-btn-border-lgt)})
(def mixin:btn-border-lone
  {:border (prim/border-solid cc/hsl-btn-border-lone)})

(def mixin:glass
  (merge
    (mm/backdrop-blur 8)
    {:background (prim/hsla cc/hb 2 80, 0.5)}))

(def mixin:glass--dark
  (merge
    (mm/backdrop-blur 8)
    {:background (prim/hsla cc/hb 2 40, 0.5)}))

(def mixin:btn-border-skeuo-bulge
  {:border-top    (prim/border-solid cc/hsl-btn-border-lgt)
   :border-left   (prim/border-solid cc/hsl-btn-border-lgt)
   :border-right  (prim/border-solid cc/hsl-btn-border-drk)
   :border-bottom (prim/border-solid cc/hsl-btn-border-drk)})

#_(def mixin:btn-border-skeuo-bulge
    (let [hb                 30
          hsl-btn-border     {:h hb, :s 98, :l 94, :a 0.08}
          hsl-btn-border-drk {:h hb, :s 78, :l 4, :a 0.38}]
      {:border-top    (prim/border-solid hsl-btn-border)
       :border-left   (prim/border-solid hsl-btn-border)
       :border-right  (prim/border-solid hsl-btn-border-drk)
       :border-bottom (prim/border-solid hsl-btn-border-drk)}))


(def mixin:btn-border-skeuo-inset
  {:border-top    (prim/border-solid cc/hsl-btn-border-drk)
   :border-left   (prim/border-solid cc/hsl-btn-border-drk)
   :border-right  (prim/border-solid cc/hsl-btn-border-lgt)
   :border-bottom (prim/border-solid cc/hsl-btn-border-lgt)})

(def mixin:box-shadow-depr
  {:box-shadow
   (str "inset -1px -1px 0px 0px " (prim/hsl-str cc/hsl-btn-border-lgt) ", "
        "inset  1px  1px 0px 0px " (prim/hsl-str cc/hsl-btn-border-drk+))})

(def mixin:box-shadow-depr+
  {:box-shadow
   (str "inset -1px -1px 0px 0px " (prim/hsla 0 0 89 0.2) ", "
        "inset  1px  1px 0px 0px " (prim/hsla 0 0 16 0.3))})

(def mixin:box-shadow-under
  {:box-shadow (prim/box-shadow-expr 0 1 0 cc/hsl-btn-border--dol)})

(def mixin:box-shadow-under-0
  {:box-shadow (prim/box-shadow-expr 0 0 0 cc/hsl-btn-border--dol)})

(def mixin:box-shadow-select
  {:box-shadow
   (str "inset 0px 0px 0px 1px " (prim/hsl-str cc/hsl-btn-border-lgt))})

(def mixin:control
  {:cursor :pointer})

;; Menu/tab washes: same direction for hover → active (no darken-then-lighten).
;; LOD (light pane, dark text): lighten, then lighter.
;; DOL (dark pane, light text): darken, then darker.
(def menu-item-bg-lod-hover  (prim/hsla 0 0 100 0.18))
(def menu-item-bg-lod-active (prim/hsla 0 0 100 0.36))
(def menu-item-bg-dol-hover  (prim/hsla 0 0 0 0.12))
(def menu-item-bg-dol-active (prim/hsla 0 0 0 0.28))

;; Controls with a fill glow; bare text and icons fade (mm/mixin:fade). No control draws an outline.
(def mixin:glow--hover
  "Under the pointer, for a control on a pane: a light wash and a faint halo."
  (merge {:background mm/glow-wash :transition "all 0.1s ease-in-out"}
         mm/mixin:glow--hover))

(def mixin:glow--focus
  "Keyboard focus: the halo alone, so it is safe on any fill."
  mm/mixin:glow--focus)

(def mixin:glow--text
  "Hover and focus of bare text (an inline field, a word button): a soft band
   of light behind it, drawn outside the box so nothing shifts."
  {:outline             :none
   :background          mm/glow-wash
   :border-bottom-color :transparent
   :border-radius       :2px
   :box-shadow          (str "0 0 4px 4px " mm/glow-wash)})

(def mixin:transition
  {:transition "all 0.1s ease-in-out"})

;; Scrollports inside panes. The app root sets a navy scrollbar-color (inherited),
;; which looks wrong on glass panes — override with a neutral, quiet thumb.
;; UIv4 rule: the scrollport must touch the pane border (no padding on the
;; scrollport's parent, put insets on the scrollport / its content instead),
;; so the thumb sits flush against the edge.
(def mixin:scrollbar-quiet
  {:scrollbar-width :thin
   :scrollbar-color (str (prim/hsla 0 0 50 0.45) " transparent")})

(def mixin:bare-text-active-lod
  {:text-shadow     (prim/glow-text 0.7 cc/hsl-text-base-lod)
   :text-decoration "underline"})

(def mixin:bare-text-active-dol
  {:text-shadow     (prim/glow-text 0.7 {:a 0.5})
   :text-decoration "underline"})

(defn calc-pane-class
  "returns a string with pane classes"
  [pane-style]
  (case pane-style
    :pane-style/dark-on-light "ui-v4-pane ui-v4-pane--dol"
    :pane-style/dark-on-dark "ui-v4-pane ui-v4-pane--dod"
    :pane-style/light-on-light "ui-v4-pane ui-v4-pane--lol"
    :pane-style/light-on-dark "ui-v4-pane ui-v4-pane--lod"
    "ui-v4-pane ui-v4-pane--lol"))


(defn invert-pane-style [pane-style]
  (case pane-style
    :pane-style/light-on-dark :pane-style/dark-on-light
    :pane-style/dark-on-light :pane-style/light-on-dark
    ; else
    :pane-style/dark-on-light))


(defn calc-line-class
  [pane-style & [bare? mods]]
  (if bare?
    (calc-line-class (invert-pane-style pane-style) mods)
    (let [mod1 (case pane-style
                 (:pane-style/dark-on-light :pane-style/dark-on-dark) "lod"
                 (:pane-style/light-on-light :pane-style/light-on-dark) "dol"
                 "dol")]
      (bem/bem-str :ui-v4-line mods mod1))))



(defn calc-input-mods
  [pane-style]
  ;(def ps1 pane-style)
  (case pane-style
    :pane-style/dark-on-light [:mods/lod]
    :pane-style/dark-on-dark [:mods/lod]
    :pane-style/light-on-light [:mods/dol]
    :pane-style/light-on-dark [:mods/dol]
    [:mods/dol]))

(defn calc-input-class
  [pane-style & [input-type]]
  ;(def ps1 pane-style)
  (let [base (case pane-style
               :pane-style/dark-on-light "ui-v4-input ui-v4-input--lod"
               :pane-style/dark-on-dark "ui-v4-input ui-v4-input--lod"
               :pane-style/light-on-light "ui-v4-input ui-v4-input--dol"
               :pane-style/light-on-dark "ui-v4-input ui-v4-input--dol"
               "ui-v4-input ui-v4-input--dol")]
    (cond-> base
      input-type (str " ui-v4-input--" (name input-type)))))
(assert
  (= "ui-v4-input ui-v4-input--dol ui-v4-input--text"
     (calc-input-class :pane-style/light-on-dark :input.type/text)))


(defn calc-pane-icon-appearance
  "Icon color mod for content on a pane surface (matches menu :comp/appearance)."
  [pane-style]
  (case pane-style
    :pane-style/dark-on-light :form.appearance/pane-on-light
    :pane-style/light-on-dark :form.appearance/pane-on-dark
    :form.appearance/pane-on-light))


(def style-rules-btn-dotted-glow
  (list
    [".ui-v4-dotted-glow"
     {:position :relative}]
    [".ui-v4-dotted-glow::before"
     ".ui-v4-dotted-glow::after"
     {:position      :absolute
      :display       :block
      :content       "' '"
      :border        (str "2px dotted " (prim/hsla 0 0 100 0.16))
      :border-radius :4px}
     {:top    :-5px
      :left   :-5px
      :width  "calc(100% + 6px)"
      :height "calc(100% + 6px)"}]
    [".ui-v4-dotted-glow::after"
     {:top           :-9px
      :left          :-9px
      :border-radius :6px
      :width         "calc(100% + 14px)"
      :height        "calc(100% + 14px)"}]))


(def mixin:shared-br
  "shared border radius — alias for radius:md"
  radius:md)

(def ?button-physicality false)

(def mixin:btn-active
  {:border     (prim/border-solid cc/hsl-btn-border--active)
   :color      (cc/add cc/hsl-text-base-dol {:l 5})
   :background (cc/add cc/hsl-input-bg--light {:l 10, :a 0.15})})

(def mixin:v4-button
  [{:display :inline-grid
    :justify-content :center
    :align-items :center}
   mixin:shared-br
   (when ?button-physicality
     mixin:box-shadow-under)
   {:background  cc/hsl-input-bg--dark
    :color       cc/hsl-btn-lgt-text
    :padding     (:padding fonts/primitive:button)
    :height      spacings/h:control-px
    :user-select :none
    :position    :relative}
   fonts/type:label
   {:transition "all 0.2s ease-in-out"}
   {:border (prim/border-solid cc/hsl-btn-border)}
   [:&:hover
    mm/mixin:glow--hover
    {:background cc/hsl-input-bg--hover}]
   ["&:focus-visible"
    mixin:glow--focus]
   [:&:active
    {:background cc/hsl-input-bg--focus}
    {:border (prim/border-solid cc/hsl-btn-border--active)}
    (when ?button-physicality
      (merge
        mixin:box-shadow-under-0
        {:top :1px}))]
   [:&--secondary
    {:color cc/hsl-btn-secondary-lgt-text}]
   [:&--dol
    {:background cc/hsl-input-bg--light}
    {:border (prim/border-solid cc/hsl-btn-border--dol)}
    {:color cc/hsl-text-base-dol}
    [:&:hover
     {:background mm/glow-wash}]
    [:&:active
     {:color (cc/add cc/hsl-text-base-dol {:l 5})}
     {:background (cc/add cc/hsl-input-bg--light {:l 10, :a 0.15})}]]

   ; Ghost/icon-only button — no border, no background, inherits color
   ; appearance: none fully resets native button rendering in all browsers
   [:&--icon
    {:appearance "none"
     :background "transparent"
     :border     "none"
     :box-shadow "none"
     :outline    "none"
     :height     :auto
     :padding    (sc/d-step-x-px 1)
     :color      :inherit
     :cursor     :pointer}
    mm/mixin:fade
    [:&:hover
     mm/mixin:fade--hover
     {:background :transparent
      :box-shadow :none}]
    ["&:focus-visible"
     mm/mixin:fade--hover
     mixin:glow--focus]
    [:&:active
     {:background cc/hsl-input-bg--focus}]]

   ; Bare text button, an icon may lead it: no fill, no border, the size of
   ; the text around it
   [:&--textual
    {:display    :inline-flex
     :gap        :4px
     :background :transparent
     :border     :none
     :box-shadow :none
     :height     :auto
     :padding    0
     :font-size  :inherit
     :color      :inherit
     :cursor     :pointer}
    mm/mixin:fade
    [:&:hover
     mm/mixin:fade--hover
     {:background :transparent
      :box-shadow :none}]
    ["&:focus-visible"
     mm/mixin:fade--hover
     mixin:glow--focus]
    [:&:active
     {:background :transparent
      :border     :none}]]])


(defn- calc-autofill-rules
  "A field the browser filled in looks like any other. The browser's own background
   and colour are !important: its background is cut to the letters, which cover it,
   and the field's fill is drawn as an inner shadow, beside the halo."
  [{:input/keys [ink fill fill--hover fill--focus]}]
  (let [calc-shadow (fn [fill & [halo]]
                      {:box-shadow (cond->> (str "inset 0 0 0 100px " fill)
                                     halo (str (:box-shadow halo) ", "))})]
    (list
      ;; hover, focus and active set :background, which undoes the clip
      ["&:-webkit-autofill"
       "&:-webkit-autofill:hover"
       "&:-webkit-autofill:focus"
       "&:-webkit-autofill:active"
       {:-webkit-background-clip :text
        :background-clip         :text
        :-webkit-text-fill-color ink
        :caret-color             ink
        :font-size               "1em !important"}
       (calc-shadow fill)]
      ["&:-webkit-autofill:hover"
       (calc-shadow fill--hover mm/mixin:glow--hover)]
      ["&:-webkit-autofill:focus"
       (calc-shadow fill--focus mm/mixin:glow--focus)])))

(def mixin:v4-input
  [mixin:shared-br
   fonts/type:body
   {:background  cc/hsl-input-bg--dark
    :color       cc/hsl-text-base-lod
    :padding     (:padding fonts/primitive:input)
    :height      spacings/h:control-px
    :line-height 1.4}
   {:border (prim/border-solid cc/hsl-input-border)}
   mixin:transition

   ["&::placeholder"
    {:color cc/hsl-placeholder-dol}]

   [:&--text
    {:box-shadow "none"
     :border     (prim/border-solid cc/hsl-input-border)}
    (calc-autofill-rules
      {:input/ink         cc/hsl-text-base-lod
       :input/fill        (prim/hsl-str cc/hsl-input-bg--dark)
       :input/fill--hover (prim/hsl-str cc/hsl-input-bg--hover)
       :input/fill--focus (prim/hsl-str cc/hsl-input-bg--focus)})]

   [:&:hover
    mm/mixin:glow--hover
    {:background cc/hsl-input-bg--hover}]

   [:&:active
    :&:focus
    {:color      cc/hsl-input-text--focus
     :background cc/hsl-input-bg--focus}]
   ["&:focus-visible"
    mixin:glow--focus]

   [:&--dol
    "&--dol[contenteditable]"
    {:background cc/hsl-input-bg--light}
    {:color cc/hsl-text-base-dol}
    {:border (prim/border-solid cc/hsl-input-border--dol)}
    ["&::placeholder"
     {:color cc/hsl-placeholder-dol}]
    [:&:hover
     {:background mm/glow-wash}]
    [:&:active
     :&:focus
     {:color      cc/hsl-input-text-dol--focus
      :background cc/hsl-input-bg--focus}
     mixin:btn-active]]
   ["&--dol.ui-v4-input--text"
    (calc-autofill-rules
      {:input/ink         cc/hsl-text-base-dol
       :input/fill        (prim/hsl-str cc/hsl-input-bg--light)
       :input/fill--hover mm/glow-wash
       :input/fill--focus (prim/hsl-str (:background mixin:btn-active))})]

   [:&--lod
    ["&::placeholder"
     {:color cc/hsl-placeholder-lod}]]])





(def mixin:pane-light-on-dark
  (merge
    (mm/backdrop-blur 10)
    radius:lg
    cc/mixin:pane-material--light))

(def mixin:padded-row
  "Row chrome: at least one row tall, but may grow (guests, description, etc.).
   Fixed height crushed expanded task body rows in central."
  {:padding    (sc/d-step-x-px 1 4)
   :min-height spacings/h:row-px
   :box-sizing :border-box})

(def mixin:text-single-line
  "Menu items, nav rows, chips, tab labels: text never wraps. Long labels are
   clipped with an ellipsis. The element must have `min-width: 0` in its grid/flex parent."
  {:white-space   :nowrap
   :overflow      :hidden
   :text-overflow :ellipsis
   :min-width     0})

(def mixin:pane-dark-on-light
  (merge
    (mm/backdrop-blur 10)
    radius:lg
    cc/mixin:pane-material--dark))

(def mixin:pane-dark-on-dark
  ;; this for darker background
  (merge
    radius:lg
    {:background    (prim/hsla cc/hb, 5, 86, 0.09)
     :color         (prim/hsl-str cc/hsl-text-base-lod)
     :border-top    (prim/border-solid cc/hsl-btn-border-lgt)
     :border-left   (prim/border-solid cc/hsl-btn-border-lgt)
     :border-right  (prim/border-solid cc/hsl-btn-border-drk)
     :border-bottom (prim/border-solid cc/hsl-btn-border-drk)}))

(def cta-grad-lod--default
  (prim/linear-gradient
    :gradient/to-right
    (prim/hsl-str (cc/add cc/hsl-btn-bg-cta-blue {:l 10}))
    (prim/hsl-str (cc/add cc/hsl-btn-bg-cta-blue-2 {:l 10}))))

(def cta-grad-lod--hover
  (prim/linear-gradient
    :gradient/to-right
    (prim/hsl-str (cc/add cc/hsl-btn-bg-cta-blue {:l 15}))
    (prim/hsl-str (cc/add cc/hsl-btn-bg-cta-blue-2 {:l 15}))))

(def cta-grad-lod--active
  (prim/linear-gradient
    :gradient/to-right
    (prim/hsl-str (cc/add cc/hsl-btn-bg-cta-blue {:l 20}))
    (prim/hsl-str (cc/add cc/hsl-btn-bg-cta-blue-2 {:l 20}))))

(def cta-grad-dol--default
  (prim/linear-gradient
    :gradient/to-right
    (prim/hsl-str (cc/add cc/hsl-btn-bg-cta-blue {:l 5}))
    (prim/hsl-str (cc/add cc/hsl-btn-bg-cta-blue-2 {:l 8}))))

(def cta-grad-dol--active
  (prim/linear-gradient
    :gradient/to-right
    (prim/hsl-str (cc/mult cc/hsl-btn-bg-cta-blue {:l 1.4}))
    (prim/hsl-str (cc/mult cc/hsl-btn-bg-cta-blue-2 {:l 1.4}))))


;;; UI v4 style-rules (split by component for maintainability) ;;;

(def style-rules-foundation
  (list
    fonts/font-classes
    spacings/margins-classes

    ["::selection"
     {:padding        "1px"
      :border-radius  :4px
      :background     (prim/hsl-str cc/hsl-selection)
      :outline        "4px dotted #e73"
      :outline-offset :4px}]

    [:.v4-glass
     mixin:glass
     [:&--dark
      mixin:glass--dark]]

    [:.g-min-width-880
     {:min-width :880px
      :max-width :100%}]
    [:.g-min-width-800
     {:min-width :800px
      :max-width :100%}]

    [:.ui-v4-heading-x1
     fonts/type:heading-md]
    [:.ui-v4-heading-x2
     fonts/type:heading-sm]

    [:.g-br2
     {:border-radius :2px}]
    [:.g-br3
     {:border-radius :3px}]

    [:.ui-v4-pad-row
     mixin:padded-row]

    [:.ui4-task
     [:&__controls-row
      {:display :none}]]))


(def style-rules-svg-icon
  (list
    [:.svg-icon
     {:stroke-width :12px}
     ["& svg"
      {:fill   cc/hsl-text-base-lod
       :stroke cc/hsl-text-base-lod}]
     ["&.svg-icon--outline svg"
      {:fill :none}]
     ["&.svg-icon--calendar"
      {:stroke-width 0}
      ["& svg" {:fill :currentColor}]
      ["& path" {:fill :unset}]]
     ["&.svg-icon--external"
      "&.svg-icon--music-2"
      {:stroke-width 0}]
     ["&.svg-icon--branches"
      {:stroke-width :12px}]
     ["&.svg-icon--star-filled"
      {:stroke-width :8px
       :stroke       "hsl(40, 80%, 50%)"
       :fill         "hsl(40, 80%, 50%)"
       :filter       "drop-shadow(0px 0px 1px hsl(0, 0%, 40%))"}
      ["& svg"
       {:fill   "hsl(40, 80%, 50%)"
        :stroke "hsl(40, 80%, 50%)"}]
      ["& polygon"
       {:fill         :unset
        :stroke       :unset
        :stroke-width :unset
        :filter       :none}]
      ["&.svg-icon--pane-on-dark"
       {:stroke "hsl(40, 80%, 74%)"
        :fill   "hsl(40, 80%, 64%)"
        :filter "drop-shadow(0px 0px 1px hsla(0, 0%, 90%, 0.3))"}
       ["& svg"
        {:fill   "hsl(40, 80%, 64%)"
         :stroke "hsl(40, 80%, 74%)"}]]]]))


(def style-rules-panes
  (list
    ;; panes of a page lie flat side by side; one that opens over another casts a shadow
    [:.ui-v4-pane--floating
     mixin:shadow-pane]

    [:.ui-v4-pane--dod
     mixin:pane-dark-on-dark]

    [:.ui-v4-pane--lod
     mixin:pane-light-on-dark
     [".svg-icon svg"
      {:fill   cc/hsl-text-base-dol
       :stroke cc/hsl-text-base-dol}]
     [".svg-icon--outline svg"
      {:fill :none}]
     [".svg-icon--star-filled"
      {:stroke-width :8px
       :stroke       "hsl(40, 80%, 74%)"
       :fill         "hsl(40, 80%, 64%)"
       :filter       "drop-shadow(0px 0px 1px hsla(0, 0%, 90%, 0.3))"}]
     [".svg-icon--star-filled svg"
      {:fill   "hsl(40, 80%, 64%)"
       :stroke "hsl(40, 80%, 74%)"}]
     [".svg-icon--star-filled polygon"
      {:fill         :unset
       :stroke       :unset
       :stroke-width :unset
       :filter       :none}]]

    [:.ui-v4-pane--dol
     mixin:pane-dark-on-light
     [".svg-icon svg"
      {:fill   cc/hsl-text-base-lod
       :stroke cc/hsl-text-base-lod}]
     [".svg-icon--outline svg"
      {:fill :none}]
     [".svg-icon--star-filled"
      {:stroke-width :8px}]
     [".svg-icon--star-filled svg"
      {:fill   "hsl(40, 80%, 50%)"
       :stroke "hsl(40, 80%, 50%)"}]
     [".svg-icon--star-filled polygon"
      {:fill         :unset
       :stroke       :unset
       :stroke-width :unset
       :filter       :none}]]))


(def style-rules-buttons
  (list
    #_style-rules-btn-dotted-glow

    [:.ui-v4-button
     (seq mixin:v4-button)
     [:&--cta
      {:background cta-grad-lod--default}
      ["&:hover"
       {:background cta-grad-lod--hover}]
      ["&:active"
       {:background cta-grad-lod--active}]]]
    ;; Icon-only buttons use `color: inherit` but global `.svg-icon` forces LOD fill —
    ;; combined modifier restores DOL stroke/fill after `.ui-v4-button--dol` loses to `--icon`.
    [".ui-v4-button--icon.ui-v4-button--dol"
     {:color cc/hsl-text-base-dol}
     [".svg-icon svg"
      {:fill   cc/hsl-text-base-dol
       :stroke cc/hsl-text-base-dol}]
     [".svg-icon--outline svg"
      {:fill :none}]]
    [".ui-v4-button--icon.ui-v4-button--danger:hover .svg-icon svg"
     {:fill   cc/hsl-state-error
      :stroke cc/hsl-state-error}]

    [:.ui-v4-button--cta.ui-v4-button--dol
     {:background cta-grad-dol--default}
     ["&:active"
      {:color (cc/add cc/hsl-text-base-dol {:l 5})}
      {:background cta-grad-dol--active}]]))


(def style-rules-inputs
  (list
    [:.ui-v4-input
     (seq mixin:v4-input)
     [:&--text
      {:box-shadow "none"
       :border     (prim/border-solid cc/hsl-input-border)}]
     [:&--select
      fonts/type:label
      radius:md
      {:appearance            :none
       :-webkit-appearance    :none
       :width                 :100%
       :max-width             :100%
       :box-sizing            :border-box
       :cursor                :pointer
       :padding-inline-start  (sc/d-step-x-px 1)}]
     [:&--select-multi
      fonts/type:caption]
     [:&--dol
      {:border (prim/border-solid cc/hsl-input-border--dol)}]]
    [".ui-v4-input--dol.ui-v4-input--text"
     ".ui-v4-input--dol.ui-v4-input--select"
     ".space-ui-select.ui-v4-input--dol"
     {:color  (prim/hsl-str cc/hsl-text-base-dol)
      :border (prim/border-solid cc/hsl-input-border--dol)}]
    [".ui-v4-input--lod.ui-v4-input--select"
     ".space-ui-select.ui-v4-input--lod"
     {:border (prim/border-solid cc/hsl-input-border)}]
    [".space-ui-select.ui-v4-input"
     ".ui-v4-input.ui-v4-input--select"
     radius:md
     {:padding-inline-start (sc/d-step-x-px 1)}]

    [".line__control > .contenteditable.ui-v4-input--dol:empty::before"
     {:color (prim/hsl-str cc/hsl-placeholder-dol)}]
    [".line__control > .contenteditable.ui-v4-input--lod:empty::before"
     {:color (prim/hsl-str cc/hsl-placeholder-lod)}]

    ;; Bio is a contenteditable, not a <textarea>. Grow with wrapped text up to
    ;; 4 body lines, then scroll inside. Padding 8px×2 (primitive:input) + 4×1.4em
    ;; (mixin:v4-input line-height).
    [".line--textarea .contenteditable"
     ".lp-form .line--textarea .contenteditable"
     {:height                :auto
      :min-height            spacings/h:control-px
      :max-height            (str "calc(" (sc/d-step-x-px 2) " + 4 * 1.4em)")
      :overflow-x            :hidden
      :overflow-y            :auto
      :overscroll-behavior   :contain
      :white-space           :pre-wrap
      :overflow-wrap         :break-word
      :word-break            :break-word
      :resize                :none}]
    [".lp-form .line--textarea"
     {:align-items :start}]
    [".lp-form .line--textarea .line__label--textarea"
     fonts/type:body
     {:place-self   "start start"
      :padding-top  (sc/d-step-x-px 1)
      :line-height  1.4}]
    ;; above its field the label needs no air to meet the first line
    (gs/at-media sc/mq:lt-ipad--portrait
      [".lp-form .line--textarea.line--wrap-mobile .line__label--textarea"
       {:padding-top 0
        :line-height :24px}])

    [:.line__hint
     fonts/type:caption
     {:margin 0}]
    [:.ui-v4-line
     [:.line__hint
      fonts/type:caption
      {:color (prim/hsl-str cc/hsl-text-base-lod)}]]
    [:.ui-v4-line--dol
     [:.line__hint
      fonts/type:caption
      {:color (prim/hsl-str cc/hsl-text-base-dol)}]]

    [".line__control--select .space-ui-select-wrapper"
     {:display   :block
      :width     :100%
      :max-width :100%}]

    [".space-ui-select-wrapper"
     {:position :relative}
     {:display :inline-block}
     [".space-ui-select"
      ;; Room for ::after chevron (right 8px) + ≥8px inset before label text
      {:padding-inline-start (sc/d-step-x-px 1)
       :padding-right        (sc/d-step-x-px 3)}]
     ["&::after"
      {:content   "'\\25BC'" ; "'▼'"
       :display   :block
       :position  :absolute
       :top       :50%
       :right     :8px
       :transform (prim/translate-y "-50%")
       :font-size :10px
       :opacity 0.8}]]))


(def style-rules-modal
  (list
    [:.ui-v4-modal
     mixin:shadow-pane
     {:padding (:padding fonts/primitive:modal)
      :width   (:width fonts/primitive:modal)}
     [:&__title
      fonts/type:heading-md]
     [:&__text
      fonts/type:body]
     [:&__controls
      {:display         :grid
       :grid-auto-flow  :column
       :justify-content :space-between
       :grid-gap        spacings/gap:section-px}]]))


(def style-rules-menu-items
  (list
    [:.ui4-on-pane-item
     [:&:hover
      {:background menu-item-bg-lod-hover}]
     [:&--active
      :&--active:hover
      {:background menu-item-bg-lod-active}]]
    [:.ui-v4-pane--dol
     [:.ui4-on-pane-item
      [:&:hover
       {:background menu-item-bg-dol-hover}]
      [:&--active
       :&--active:hover
       {:background menu-item-bg-dol-active}]]]

    [:.ui4-select-option--active
     {:background (prim/hsla cc/hb, 20, 8, 0.19)}]))


(def style-rules-form-lines
  (list
    ;; Form lines — keep default 0.4fr/0.6fr grid; pill groups live inside the control column only.
    [".lp-form .line"
     {:width :100% :min-width 0 :max-width :100%}]
    [".lp-form .line__control"
     {:min-width 0 :max-width :100%}]
    [".line--select-multi .line__label"
     {:place-self "center start"}]
    ;; Compound class beats .line__control--select-multi { width: max-content }.
    [".line__control.line__control--select-multi.line__control--width-full"
     ".lp-form .line__control--width-full"
     {:display       :grid
      :width         :100%
      :min-width     0
      :max-width     :100%
      :place-self    "center stretch"
      :justify-self  :stretch
      :justify-items :stretch
      :align-self    :center}]
    [".lp-form .line--hinted"
     {:height        :auto
      :align-content :start}]))


(def style-rules-pills
  "Pills of select-multiple and radio-pill-group on a UIv4 pane: their size, and
   glass for the chosen one. --lod is a dark pane (light text), --dol a light one.
   Joined (--nogap) pills keep their segment corners, compact ones their size."
  (list
    [".select-multi-mk1:has(.ui-v4-input--select-multi):where(:not(.select-multi-mk1--compact))"
     {:gap (str "var(--comp-gap, " (sc/d-step-x-px 0.5) ")")}]
    [".select-multi-mk1:where(:not(.select-multi-mk1--compact)) .select-multi-mk1__item__label.ui-v4-input--select-multi"
     fonts/type:label
     {:min-width spacings/h:control-px
      :padding   (sc/d-step-x-px 0 1)}]
    [".select-multi-mk1:where(:not(.select-multi-mk1--compact)) :where([type=radio]) + .select-multi-mk1__item__label.ui-v4-input--select-multi"
     {:padding (sc/d-step-x-px 0 2)}]
    [".select-multi-mk1:not(.select-multi-mk1--compact):not(.select-multi-mk1--nogap) > .select-multi-mk1__item > .select-multi-mk1__item__label.ui-v4-input--select-multi"
     radius:lg]

    [".select-multi-mk1__item__label.ui-v4-input--select-multi.ui-v4-input--dol"
     {:background (prim/hsl-str cc/hsl-pill-bg--dol)
      :border     (prim/border-solid cc/hsl-pill-border--dol)
      :color      (prim/hsl-str cc/hsl-pill-text--dol)}]
    [".select-multi-mk1__item__input:checked + .select-multi-mk1__item__label.ui-v4-input--dol"
     {:background (prim/hsl-str cc/hsl-pill-chosen-bg--dol)
      :border     (prim/border-solid cc/hsl-pill-chosen-border--dol)}]
    [".select-multi-mk1__item__input:checked + .select-multi-mk1__item__label.ui-v4-input--lod"
     {:background (str "linear-gradient(" (prim/hsl-str cc/hsl-pill-chosen-warmth) ", "
                       (prim/hsl-str cc/hsl-pill-chosen-warmth) ") border-box, "
                       (prim/hsl-str cc/hsl-pill-chosen-bg) " border-box")
      :border     (prim/border-solid cc/hsl-pill-chosen-border)
      :color      (prim/hsl-str cc/hsl-pill-chosen-text)}]))


(def style-rules-switch
  "Switch track chrome matches text inputs per --dol / --lod.
   Background only when unchecked so :checked green still wins."
  (list
    [".space-ui-switch.ui-v4-input"
     {:box-sizing :border-box
      :border     (prim/border-solid "transparent")}]
    [".space-ui-switch.ui-v4-input--dol"
     {:border (prim/border-solid cc/hsl-input-border--dol)}
     ["&:not(:checked)"
      {:background cc/hsl-input-bg--light}]
     ["&:not(:checked):hover"
      {:background mm/glow-wash}]
     ["&:not(:checked):focus"
      {:background cc/hsl-input-bg--focus}]]
    [".space-ui-switch.ui-v4-input--lod"
     {:border (prim/border-solid cc/hsl-input-border)}
     ["&:not(:checked)"
      {:background cc/hsl-input-bg--dark}]
     ;; the knob is dark by default, for a light pane
     ["&:not(:checked)::after"
      {:background cc/hsl-btn-secondary-lgt-text}]
     ["&:not(:checked):hover"
      {:background cc/hsl-input-bg--hover}]
     ["&:not(:checked):focus"
      {:background cc/hsl-input-bg--focus}]]))


(def style-rules-ui-v4
  (concat
    style-rules-foundation
    style-rules-svg-icon
    style-rules-panes
    style-rules-buttons
    style-rules-inputs
    style-rules-modal
    style-rules-menu-items
    style-rules-form-lines
    ;; After .ui-v4-input — definitions live in space-ui; re-emit for cascade order.
    select-multi/style-rules
    style-rules-pills
    switch/style-rules
    ;; Pane-aware switch track: match text-input bg/border (must follow switch/style-rules).
    style-rules-switch
    form-styles/style-rules))
