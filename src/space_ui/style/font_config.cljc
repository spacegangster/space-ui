(ns space-ui.style.font-config)

;; System UI + Georgia.
;; System UI + Aesthet Nova.
;; System UI + Kazimir.
;; System UI + Inter.
;; System UI + Pangram Sans.
;; System UI + Selecta.


;;;; Font families ;;;;

(def x:ff-helvetica-neue
  {:font-family "'Helvetica Neue', Helvetica, system-ui, Arial"})

(def x:ff-system-ui
  {:font-family "system-ui, 'Helvetica Neue', Helvetica, Arial"})

(def x:ff-pt-sans
  {:font-family "'PT Sans', system-ui, 'Helvetica Neue', Helvetica, Arial"})

(def x:ff-heading
  x:ff-system-ui)

;; Helvetica Neue, Helvetica are bad for headings
;; System UI and PT Sans are better
;; System UI has more font-weights built in
;; probably we can explore parametric fonts


;;;; Font weights ;;;;

(def fw:light   {:font-weight 300})
(def fw:regular {:font-weight 400})
(def fw:medium  {:font-weight 500})


;;;; Font-size scale ;;;;
;; 8px grid-aligned: grows by 2 at small end, then by multiples of 8.
;; 12  14  16  20  24  32  48  72
;; +2  +2  +4  +4  +8  +16 +24

(def x:fs-12 {:font-size :12px})
(def x:fs-14 {:font-size :14px})
(def x:fs-16 {:font-size :16px})
(def x:fs-20 {:font-size :20px})
(def x:fs-24 {:font-size :24px})
(def x:fs-32 {:font-size :32px})
(def x:fs-48 {:font-size :48px})
(def x:fs-72 {:font-size :72px})


;;;; Semantic type tokens ;;;;
;; Each bundles font-size, line-height, letter-spacing, and (where relevant) font-weight.
;; Use these in components instead of raw x:fs-* defs.

(def type:caption
  "12px — timestamps, secondary metadata, fine print"
  {:font-size :12px, :line-height 1.4, :letter-spacing :0.02em})

(def type:label
  "14px — form labels, menu items, control text"
  {:font-size :14px, :line-height 1, :letter-spacing :0.01em})

(def type:body-sm
  "14px — secondary body text, descriptions, hints"
  {:font-size :14px, :line-height 1.5, :letter-spacing :0.01em})

(def type:body
  "16px — primary body / content text"
  {:font-size :16px, :line-height 1.5, :letter-spacing :normal})

(def type:heading-sm
  "20px — sub-section headings, card titles"
  (merge {:font-size :20px, :line-height 1.25, :letter-spacing :0.02em, :word-spacing :0.02em}
         fw:light x:ff-heading))

(def type:heading-md
  "24px — section headings, component titles"
  (merge {:font-size :24px, :line-height 1.25, :letter-spacing :0.02em, :word-spacing :0.02em}
         fw:light x:ff-heading))

(def type:heading-lg
  "32px — page/panel titles, large component headings"
  (merge {:font-size :32px, :line-height 1.2, :letter-spacing :0.02em, :word-spacing :0.03em}
         fw:light x:ff-heading))

(def type:display
  "48px — hero, splash, display text"
  (merge {:font-size :48px, :line-height 1.1, :letter-spacing :0.01em}
         fw:light x:ff-heading))

(def type:display-lg
  "72px — oversized display, decorative"
  (merge {:font-size :72px, :line-height 1.05, :letter-spacing :0.01em}
         fw:light x:ff-heading))


;;;; User-content (prose) type tokens ;;;;
;; User-authored rich text lives inside a `.prose` wrapper.
;; These tokens define how user formatting (h1, h2, bold, italic, etc.)
;; renders *inside* content areas (notes, task descriptions).
;;
;; Chrome vs Content:
;;   Chrome  = app UI (labels, buttons, menus, captions) — compact, task-focused.
;;             Uses type:label, type:caption, type:body-sm, etc.
;;   Content = user-authored text (notes, descriptions) — generous spacing, readable.
;;             Uses type:body as base; h1/h2 pull from heading tokens; inline marks
;;             (bold, italic, strike, underline, link) modify the running text.
;;
;; The .prose wrapper sets the base and overrides child elements so user content
;; renders consistently regardless of where it's placed.

(def prose:base
  "Base for user content blocks — 16px body, generous line-height."
  type:body)

(def prose:h1
  "User h1 — maps to heading-md (24px). Distinct from page titles (heading-lg)."
  (merge type:heading-md {:margin-top "1.25em" :margin-bottom "0.5em"}))

(def prose:h2
  "User h2 — maps to heading-sm (20px)."
  (merge type:heading-sm {:margin-top "1em" :margin-bottom "0.375em"}))

(def prose:paragraph-gap
  "Vertical spacing between paragraphs in user content."
  {:margin-top "0.75em"})

(def prose:link
  "User links — underlined, accent-colored (color set by .prose wrapper)."
  {:text-decoration :underline
   :text-underline-offset :2px})

(def prose:code-inline
  "Inline code in user content."
  {:font-family "ui-monospace, monospace"
   :font-size   :0.9em
   :padding     "1px 4px"
   :border-radius :3px})

(def prose:code-block
  "Code blocks in user content."
  {:font-family "ui-monospace, monospace"
   :font-size   :0.9em
   :padding     "12px 16px"
   :border-radius :4px
   :white-space :pre-wrap})


;;;; Form field primitives ;;;;

(def primitive:form-field
  "A form field cell: label + input + validation tip.
   The validation tip space is always reserved (min-height) to prevent layout shift."
  {:gap             "4px"
   :tip-min-height  "20px"
   :tip-font        type:caption})

(def primitive:form-section
  "A section within a form: section title + group of fields."
  {:gap             "16px"
   :title-font      type:heading-sm
   :title-margin-bottom "8px"})


;;;; Legacy heading presets (kept for backward compat) ;;;;

(def xl:large-component-heading
  (list
    x:fs-32
    x:ff-heading
    {:font-weight 300}
    {:letter-spacing :0.02em
     :word-spacing   :0.03em}))

(def xl:medium-component-heading
  (list
    x:fs-24
    x:ff-heading
    {:font-weight 300}
    {:letter-spacing :0.02em
     :word-spacing   :0.02em}))

(def xl:regular-component-heading
  (list
    x:fs-20
    x:ff-heading
    {:font-weight 300}
    {:letter-spacing :0.02em
     :word-spacing   :0.02em}))


;;;; CSS utility classes ;;;;

(def font-classes
  (list
    ;; Raw size classes
    [:.g-fs-12 {:font-size :12px}]
    [:.g-fs-14 {:font-size :14px}]
    [:.g-fs-16 {:font-size :16px}]
    [:.g-fs-20 {:font-size :20px}]
    [:.g-fs-24 {:font-size :24px}]
    [:.g-fs-32 {:font-size :32px}]
    [:.g-fs-48 {:font-size :48px}]
    [:.g-fs-72 {:font-size :72px}]

    ;; Semantic type classes (size + line-height + spacing)
    [:.type-caption    type:caption]
    [:.type-label      type:label]
    [:.type-body-sm    type:body-sm]
    [:.type-body       type:body]
    [:.type-heading-sm type:heading-sm]
    [:.type-heading-md type:heading-md]
    [:.type-heading-lg type:heading-lg]
    [:.type-display    type:display]
    [:.type-display-lg type:display-lg]))


;;;; Component size primitives ;;;;
;; Colorless dimensional specs — only size, font, weight, line-height, padding, border-radius.
;; These describe the spatial "skeleton" that every themed variant shares.

(def primitive:button
  "Height 40px (5×8). Padding 0 14px. Font: label (14px, lh 1). Radius 4px."
  {:height         :40px
   :padding        "0px 14px"
   :font-size      :14px
   :line-height    1
   :letter-spacing :0.01em
   :border-radius  :4px})

(def primitive:input
  "Height 40px (5×8). Padding 8 12px. Font: body (16px, lh 1). Radius 4px."
  {:height         :40px
   :padding        "8px 12px"
   :font-size      :16px
   :line-height    1
   :border-radius  :4px})

(def primitive:menu-item
  "Height 48px (6×8). Padding 8 16px. Icon 20px. Gap 12px. Font: label (14px, lh 1)."
  {:height         :48px
   :padding        "8px 16px"
   :font-size      :14px
   :line-height    1
   :border-radius  0})

(def primitive:task-row
  "Small card row. Height 48px (6×8). Padding 0 12px. Font: body (16px, lh 1). Radius 4px."
  {:height         :48px
   :padding        "0px 12px"
   :font-size      :16px
   :line-height    1
   :border-radius  :4px})

(def primitive:task-controls-row
  "Expanded controls row. Height 40px (5×8). Padding 0 12px. Font: label (14px). Radius 0 0 4 4."
  {:height         :40px
   :padding        "0px 12px"
   :font-size      :14px
   :line-height    1
   :border-radius  "0px 0px 4px 4px"})

(def primitive:modal
  "Width 440px (55×8). Padding 24 32px. Title: heading-lg (32px, lh 1.2). Body: body (16px, lh 1.5). Radius 8px."
  {:width          "440px"
   :padding        "24px 32px"
   :border-radius  :8px
   :title          type:heading-lg
   :body           type:body
   :controls-gap   "24px"})

(def primitive:form-panel
  "Large panel (profile, settings). Width ~500px. Padding 32 32px. Title: heading-lg (32px, lh 1.2). Lines gap 24px. Radius 8px."
  {:width          "500px"
   :padding        "32px 32px"
   :border-radius  :8px
   :title          type:heading-lg
   :lines-gap      "24px"
   :footer-height  :40px})

