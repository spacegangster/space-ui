(ns space-ui.style.color-core
  "Color token system organized around theme derivations.

   Theme model:
   - LOD (Light-on-Dark): light text on dark surfaces.
     A dark pane sitting on a light/gradient background, or a standalone dark bg.
   - DOL (Dark-on-Light): dark text on light surfaces.
     A light pane sitting on a dark background, or bare light bg with no pane.

   Sections flow from primitives → text pair → per-theme surface tokens → shared states → panes.

   The one place for the colours of a pane and of its light. space-ui.style.panes only calculates
   with them, and the dev card Light is where to try others.")


;;; 1. Helpers ;;;

(defn add [color mod]
  (merge-with + color mod))

(defn round2 [v]
  (let [rounded (/ (Math/round (* 100.0 v)) 100.0)]
    (if (== rounded (Math/floor rounded)) (long rounded) rounded)))
(assert (= [30 0.55 4.41] (mapv round2 [30 0.5499 4.41])))
(defn *-rounding [v1 v2]
  (round2 (* v1 v2)))

(defn mult [color mod]
  (merge-with *-rounding color mod))
(assert (= {:l 30} (mult {:l 20} {:l 1.5})))


;;; 2. Primitives — base hue, saturation anchor, neutrals ;;;

(def hb
  "hue base — warm neutral tint applied to most UI colors"
  40)

(def sb
  "saturation base — default saturation for interactive surfaces & borders"
  20)

(def hsl-neutral-gray       {:h 0, :s 0, :l 50})
(def hsl-selection           {:h 0, :s 0, :l 50})
(def hsl-apple-blue          {:h 210, :s 100, :l 44})


;;; 3. Text base pair ;;;
;; These are the two fundamental text colors. Everything else derives from context.
;; LOD text (light) lives on dark surfaces; DOL text (dark) lives on light surfaces.

(def hsl-text-base-lod       {:h hb, :s 25, :l 95, :a 0.99})
(def hsl-text-base-dol       {:h hb, :s 5, :l 25, :a 0.99})
(def hsl-input-hint          (update hsl-text-base-lod :a - 0.2))

;; What stands on a pane reads its ink from the pane, so it needs no pane-style.
(defn ->ink
  "The ink of the pane round it: dark on a light pane, light on a dark one"
  [alpha]
  (str "hsla(var(--pane-ink, 40, 5%, 25%), " alpha ")"))

(defn ->paper
  "The other side of ->ink: a mark on a fill of ink, a disc under an inked icon"
  [alpha]
  (str "hsla(var(--pane-paper, 0, 0%, 100%), " alpha ")"))


;;; 4. Dark surface tokens (LOD context) ;;;
;; Dark gradient bg → light panes → dark text on pane.
;; When bare (no pane): light text directly on dark bg.
;;
;; Pane surface (core_styles): (prim/hsla hb 5 95 0.5) — light, semi-transparent
;; Text on pane:  hsl-text-base-dol (dark)
;; Text bare:     hsl-text-base-lod (light)

;; -- backgrounds
(def hsl-form-bg             {:h hb, :s 5, :l 6, :a 0.09})
(def hsl-input-bg--dark      {:h hb, :s sb, :l 8, :a 0.14})
(def hsl-input-bg--dark-     (update hsl-input-bg--dark :a + 0.30))

;; -- text
(def hsl-input-text          {:h hb, :s sb, :l 86, :a 0.99})
(def hsl-input-text--focus   (update hsl-text-base-lod :l + 14))
(def hsl-btn-text            hsl-text-base-lod)
(def hsl-btn-lgt-text        hsl-text-base-lod)
(def hsl-btn-secondary-lgt-text (update hsl-text-base-lod :a - 0.2))
(def hsl-placeholder-lod     {:h 0, :s 0, :l 100, :a 0.55})

;; -- the chosen pill: clear glass, 4% warmer
(def hsl-pill-chosen-bg      {:h hb, :s 25, :l 95, :a 0.26})
(def hsl-pill-chosen-warmth  {:h 35, :s 100, :l 50, :a 0.04})
(def hsl-pill-chosen-border  {:h hb, :s 45, :l 92, :a 0.80})
;; white, not the pane's ink: the glass under it is lighter than the pane
(def hsl-pill-chosen-text    {:h 0, :s 0, :l 100})

;; -- borders: light on dark surface → high-L, low-alpha
;; hsl-input-border → hsl-btn-border (+0.10 a) → hsl-btn-border--active (*1.1 L)
(def hsl-input-border        {:h hb, :s sb, :l 90, :a 0.35})
(def hsl-btn-border          (add hsl-input-border {:a 0.10}))
(def hsl-btn-border--active  (mult hsl-btn-border {:l 1.1}))


;;; 5. Light surface tokens (DOL context) ;;;
;; Light gradient bg → dark panes → light text on pane.
;; When bare (no pane): dark text directly on light bg.
;;
;; Pane surface (core_styles): (prim/hsla hb 5 20 0.5) — dark, semi-transparent
;; Text on pane:  hsl-text-base-lod (light)
;; Text bare:     hsl-text-base-dol (dark)

;; -- backgrounds
(def hsl-input-bg--light     {:h hb, :s sb, :l 96, :a 0.10})

;; -- text
(def hsl-input-text-dol--focus (update hsl-text-base-dol :l + 14))
(def hsl-placeholder-dol     {:h 0, :s 0, :l 0, :a 0.55})

;; -- borders: dark on light surface → low-L, low-alpha
;; hsl-input-border--dol → hsl-btn-border--dol (+0.10 a)
(def hsl-input-border--dol   {:h hb, :s sb, :l 10, :a 0.20})
(def hsl-btn-border--dol     (add hsl-input-border--dol {:a 0.10}))

;; -- pills: the unchosen a shade darker than the pane, the chosen one lets light through
(def hsl-pill-bg--dol            {:h hb, :s 8, :l 25, :a 0.09})
(def hsl-pill-border--dol        {:h hb, :s 8, :l 25, :a 0.12})
;; darker than the pane's ink, which the shade would leave under 4.5:1
(def hsl-pill-text--dol          {:h hb, :s 8, :l 15})
(def hsl-pill-chosen-bg--dol     {:h hb, :s 60, :l 98, :a 0.62})
(def hsl-pill-chosen-border--dol {:h 0, :s 0, :l 100})


;;; 6. Shared interactive states (both themes) ;;;
;; Mid-tone, semi-transparent — visible against both light and dark panes.
;; On LOD (dark surface) these lighten (= glow). On DOL use *-dol hover instead.

(def hsl-input-bg--hover     {:h hb, :s sb, :l 55, :a 0.25})
(def hsl-input-bg--focus     {:h hb, :s sb, :l 68, :a 0.25})

;; DOL hover: intermediate between default light wash and focus glow (not a darken).
(def hsl-input-bg--hover-dol
  {:h hb, :s sb, :l 82, :a 0.18})


;;; 6.1 Panes, and the light on them ;;;
;; A pane under the pointer, being edited, or chosen has a light laid over it, on a dark pane too.
;; Never more of its own fill: over a pale gradient that turns a dark pane darker.
;; On a dark pane it is the warm light of section 6. The edited one is thinner than on a field, or
;; the text would not read on the palest gradients.

(def pane-styles
  {:pane-style/light-on-dark {:pane/fill           {:h hb, :s 5, :l 95}
                              :pane/ink            hsl-text-base-dol
                              :pane/ink--lit       hsl-text-base-dol
                              :pane/light--pointed {:h 0, :s 0, :l 100, :a 0.36}
                              :pane/light--edited  {:h 0, :s 0, :l 100, :a 0.36}
                              :pane/light--chosen  {:h 0, :s 0, :l 100, :a 0.8}
                              :pane/scheme         :light}
   :pane-style/dark-on-light {:pane/fill           {:h hb, :s 5, :l 20}
                              :pane/ink            hsl-text-base-lod
                              :pane/ink--lit       {:h 0, :s 0, :l 100}
                              :pane/light--pointed hsl-input-bg--hover
                              :pane/light--edited  (assoc hsl-input-bg--focus :a 0.2)
                              :pane/light--chosen  (assoc hsl-input-bg--focus :a 0.2)
                              :pane/scheme         :dark}})

(def hsl-bulb "One edit in ten a task's checkbox is a bulb, space-ui.bulb" {:h 33, :s 88, :l 79})

(def min-pane-alpha "a pane is never clearer than this" 0.5)

(defn- hsl->triple [{:keys [h s l]}]
  (str h ", " s "%, " l "%"))

(defn- lay-light
  "A light over another colour, as one colour, so that it can fade in"
  [{:keys [a] :as light} under]
  (str "color-mix(in srgb, hsl(" (hsl->triple light) ") " (round2 (* 100 a)) "%, " under ")"))

(defn calc-pane-material
  "--pane-alpha is the page's: set where the gradient is known."
  [{:pane/keys [fill ink ink--lit light--pointed light--edited light--chosen scheme]}]
  (let [light?  (= :light scheme)
        filling (str "hsla(" (hsl->triple fill) ", var(--pane-alpha, " min-pane-alpha "))")]
    {:background      filling
     :color           (->ink 0.99)
     ;; for what the browser draws: a date field's icon, a select's list
     :color-scheme    scheme
     "--pane-ink"     (hsl->triple ink)
     "--pane-paper"   (if light? "0, 0%, 100%" (hsl->triple fill))
     "--pane-ink-lit" (hsl->triple ink--lit)
     "--pane-fill"    filling
     "--pane-lit"     (lay-light light--pointed filling)
     "--pane-edited"  (lay-light light--edited filling)
     "--pane-chosen"  (lay-light light--chosen filling)
     ;; the light alone, for a field that lies on a pane
     "--pane-glow"    (lay-light light--edited "transparent")
     ;; the lightness of a type's tint over the pane
     "--pane-tint-1"  (if light? "80%" "34%")
     "--pane-tint-2"  (if light? "76%" "30%")}))

(def mixin:pane-material--light (calc-pane-material (:pane-style/light-on-dark pane-styles)))
(def mixin:pane-material--dark  (calc-pane-material (:pane-style/dark-on-light pane-styles)))

(def mixin:pane-lit
  "A pane under the pointer"
  {:background  "var(--pane-lit)"
   "--pane-ink" "var(--pane-ink-lit)"})

(def mixin:pane-edited
  "A pane being edited"
  {:background  "var(--pane-edited)"
   "--pane-ink" "var(--pane-ink-lit)"})

(def mixin:pane-chosen
  "The chosen pane of a list"
  {:background  "var(--pane-chosen)"
   "--pane-ink" "var(--pane-ink-lit)"})


;;; 7. Accent / CTA colors ;;;

(def hsl-btn-bg-cta-blue     {:h 210, :s 80, :l 63, :a 0.66})
(def hsl-btn-bg-cta-blue-2   {:h 210, :s 80, :l 53, :a 0.76})
;; the blue button on a light pane, from its left to its right
(def hsl-btn-bg-cta--dol     {:h 208, :s 90, :l 85, :a 0.92})
(def hsl-btn-bg-cta-2--dol   {:h 210, :s 88, :l 78, :a 0.92})
(def hsl-btn-cta-bg          {:h hb, :s 98, :l 94, :a 0.11})
(def hsl-btn-glow            {:h hb, :s 98, :l 94, :a 0.10})
(def hsl-yellow-btn-bg       {:h 47, :s 100, :l 54})
(def hsl-yellow-btn-text     {:h 0, :s 0, :l 34})

;; -- checkbox / toggle enabled state
(def hsl-checkbox-enabled-bg-base {:h hb, :s 54, :l 59})
(def hsl-checkbox-enabled-bg-green-hsl {:h 100, :s 24, :l 60})
(def hsl-checkbox-enabled-bg-green-lch "lch(79 132.72 136.86 / 0.55)")
(def hsl-checkbox-enabled-bg-green hsl-checkbox-enabled-bg-green-lch)
(def bg-enabled "linear-gradient(150deg, lch(79 92.72 136.86 / 0.55), lch(71 69.72 136.86 / 0.75))")


;;; 8. State colors — validation, status indicators ;;;

(def hsl-state-error         {:h 0, :s 60, :l 58})
(def hsl-state-error-text    {:h 0, :s 60, :l 65})
(def hsl-state-error-border  {:h 0, :s 60, :l 55})
(def hsl-state-success       {:h 100, :s 30, :l 55})
(def hsl-state-warning       {:h 45, :s 90, :l 58})
(def hsl-state-info          {:h 210, :s 70, :l 60})


;;; 9. Shadow colors ;;;

(def hsl-shadow-soft         {:h 0, :s 0, :l 0, :a 0.1})
(def hsl-shadow-medium       {:h 0, :s 0, :l 0, :a 0.35})
(def hsl-pane-shadow         {:h 0, :s 0, :l 0, :a 0.1})


;;; 10. Skeuomorphic border pairs (3D light/dark edges) ;;;
;; Used for bulge/inset effects — light edge on top-left, dark edge on bottom-right.

(def hsl-btn-border-lgt      {:h hb, :s 98, :l 94, :a 0.08})
(def hsl-btn-border-lone     {:h hb, :s 98, :l 94, :a 0.38})
(def hsl-btn-border-drk      {:h hb, :s 78, :l 4, :a 0.38})
(def hsl-btn-border-drk+     (update hsl-btn-border-drk :l + 10))
