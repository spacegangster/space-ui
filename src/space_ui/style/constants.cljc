(ns space-ui.style.constants
  (:require [clojure.string :as str]
            [space-ui.primitives :as prim]
            [space-ui.util.functions :as ui.f]))


;;;;; Colors ;;;;;

(def color-text--placeholders (prim/hsl  0,  0, 40))
(def color-text--placeholders2 (prim/hsl 0,  0, 60))
(def col-fg--secondary (prim/hsl  0,  0, 60))
(def color-root-menu          (prim/hsla 0, 20, 94, 0.93))

(def hsl:shadow-darker
  {:h 20, :s 50, :l 20, :a 0.3})
(def hsl:shadow-glow
  {:h 20, :s 80, :l 80, :a 0.6})



(def color:bg:input-on-pane:base
  "lightable input base"
  (prim/hsla 0, 20, 98, 0.2))

(def color:bg:input-on-pane:hover
  "lightable input base"
  (prim/hsla 0, 20, 98, 0.5))

(def color:bg:input-on-pane:focus
  "lightable input base"
  (prim/hsla 0, 20, 98, 1))


(def color:bg:input-on-pane--blue
  (prim/hsla 220, 78, 94, 0.4))

(def color:bg:input-on-pane--blue:focus
  (prim/hsla 220, 78, 94, 0.6))

(def color:border:input-on-pane
  (prim/hsl 220, 78, 89))
(def color:border:control-on-pane "hsl(0, 0%, 80%)")
(def color:border:btn-round-on-pane "hsl(0, 0%, 65%)")
(def color:border:field-group-on-pane "hsl(0, 0%, 85%)")

(def color:bg:pane-on-light
  "on a light gradient pane loses it's light gaining properties"
  (prim/hsl 203, 78, 99))

; colors for focusable pane backgrounds
(def color-lightable--filler
  "Color for lightable pane filler"
  (prim/hsla 0, 20, 94, 0.5))


;; lightable opaque system
(def color-lightable
  (prim/hsl  0, 0, 94))
(def color-lightable--bg
  (prim/hsl  0, 0, 91))
(def color:lightable-opaque--rank-2
  "lightable pane light focus"
  (prim/hsl 0, 7, 96))
(def color:lightable-opaque--rank-1
  "lightable pane full focus color"
  (prim/hsl 0, 10, 99))


;; lightable transparent system

(def hsl:lightable-a--base
  "lightable pane base color"
  {:h 0, :s 0, :l 95, :a 0.86})
(def hsl:lightable--rank-2
  "lightable pane light focus"
  {:h 0, :s 7 :l 94, :a 0.82})
(def hsl:lightable--rank-1
  "lightable pane full focus color"
  {:h 0, :s 10 :l 94, :a 0.95})


(def color-focus--plane   (prim/hsla 0, 40, 97, 0.8))
(def color-focus--plane2  (prim/hsla 0, 50, 97, 0.99))

(def color-text      (prim/hsl 0, 0, 30))
(def color-text--shy (prim/hsl 0, 0, 50))

(def color-icon--default (prim/hsl 0, 0, 60))
(def color-icon--hovered (prim/hsl 0, 0, 45))
(def color-icon--active  (prim/hsl 0, 0, 30))

(def color-control--default         (prim/hsla   0,  0, 30, 0.7))
(def color-control--textual-default (prim/hsla 220, 20, 40, 0.8))
(def color-control--textual-hovered (prim/hsla 220, 20, 40, 1))
(def color-control--hovered         (prim/hsla 210, 50, 50, 0.7))
(def color-control--active          (prim/hsla 210, 50, 50, 1))

; focus modes colors
(def color-fm--clean-light-dimmer     (prim/hsla 0, 0, 100, 1.0))
(def color-fm--clean-dark-dimmer      (prim/hsla 0, 0,   0, 1.0))
(def color-fm--color-light-dimmer     (prim/hsla 0, 0, 100, 0.1))
(def color-fm--color-dark-dimmer      (prim/hsla 0, 0,   0, 0.3))
(def color-fm--glowing-letters-dimmer (prim/hsla 0, 0,   0, 0.6))

(def color-fm--clean-light-text     (prim/hsl  0,  0, 40))
(def color-fm--clean-dark-text      (prim/hsl  0,  0, 65))
(def color-fm--color-light-text     (prim/hsl  0,  0, 25))
(def color-fm--color-dark-text      (prim/hsl  0,  0, 90))
(def color-fm--glowing-letters-text (prim/hsl 30, 20, 85))


(def col-task-bg              (prim/hsla  0  0  98 0.97))
(def col-task-bg--time-label  (prim/hsla  0  0  98 0.40))
(def col-task-bg--on-pane     (prim/hsla 90 30  80 0.5))
(def color-task-bg--focused   (prim/hsla  0  0 100 1))
(def col-task-fg              (prim/hsl   0  0  30))
(def col-task-bg--complete    (prim/hsla 90 30  80 0.5))
(def col-task-fg--complete    (prim/hsl   0  0  50))

; (def ff-logo "-apple-system, system-ui, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif")
(def ff-logo "-apple-system, system-ui, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif")
(def ff-logo--mac "-apple-system, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif")

(def ff-stack-serif
  "'Apple Garamond', 'Baskerville', 'Times New Roman', 'Droid Serif', 'Times', 'Source Serif Pro', serif")
(def ff-stack-mono
  "'SF Mono', 'Monaco', 'Inconsolata', 'Fira Mono', 'Droid Sans Mono', 'Source Code Pro', monospace")


(def ff-main
  (str "-apple-system, system-ui, BlinkMacSystemFont, 'Segoe UI', "
       "Roboto, 'Helvetica Neue', Helvetica, Arial, sans-serif"))
(def ff-email ; used in mail-service
  (str "-apple-system, 'Segoe UI', 'Helvetica Neue', Helvetica, Roboto, Arial, sans-serif"))
(def ff-main--mac
  (str "-apple-system, 'Helvetica Neue', Helvetica, sans-serif"))


;;;;; dimensions

(defn px
  ([s] (str s "px"))
  ([s1 s2] (str s1 "px " s2 "px"))
  ([s1 s2 s3] (str s1 "px " s2 "px " s3 "px"))
  ([s1 s2 s3 s4] (str s1 "px " s2 "px " s3 "px " s4 "px"))
  ([s1 s2 s3 s4 & step-values]
   (str/join " " (map px (into [s1 s2 s3 s4] step-values)))))

(defn autopx [v]
  (cond-> v (number? v) (str "px")))

(defn pixelize
  "takes a map, appends \"px\" to numeric values, making them suitable for :style"
  [style-map]
  (ui.f/map-values autopx style-map))

(defn perc [s]
  (str s "%"))

(def dim-step 8) ; px
(def dim-step-px (px dim-step)) ; px

(defn d-step-x [r]
  (* dim-step r))

(defn d-step-x-px
  ([] (d-step-x-px 1))
  ([r]
   (px (* dim-step r)))
  ([r1 r2]
   (str (px (* dim-step r1)) " "
        (px (* dim-step r2))))
  ([r1 r2 r3]
   (str (px (* dim-step r1)) " "
        (px (* dim-step r2)) " "
        (px (* dim-step r3))))
  ([r1 r2 r3 r4]
   (str (px (* dim-step r1)) " "
        (px (* dim-step r2)) " "
        (px (* dim-step r3)) " "
        (px (* dim-step r4))))
  ([r1 r2 r3 r4 & step-values]
   (str/join " " (cons (d-step-x-px r1 r2 r3 r4)
                       (map d-step-x-px step-values)))))

(def step-x
  "Alias for d-step-x-px
   (step-x 5) ; -> \"40px\""
  d-step-x-px)

(def parse-int
  #?(:cljs js/parseInt :clj #(Long/parseLong %)))

(defn- auto-expand-step [s]
  (cond-> s
          (and (string? s) (re-find #"s$" s))
          (-> (str/replace #"s$" "") (parse-int) (d-step-x-px))))

(defn dims [& vals]
  (str/join " " (mapv (comp autopx auto-expand-step prim/autoname) vals)))
(assert (= "24px 1fr 3px" (dims :3s :1fr 3)))

(defn min-max [min max]
  (str "minmax(" (prim/autoname min) ", " (prim/autoname max) ")"))

(def dim:radius2                       (d-step-x-px 0.5))
(def dim-grid-halfstep         (/ dim-step 2))
(def dim-grid-halfstep-px      (px dim-grid-halfstep))
(def dim-grid-header-height-px         (d-step-x-px 6.5))
(def dim-grid-footer-height-px         (d-step-x-px 6))
(def dim:grid:nav-item-height-px       (d-step-x-px 6.5))
(def dim:grid:nav-mini-height-px       (d-step-x-px 4))
;(def dim-grid-footer-height--mobile-px (d-step-x-px 8))
(def dim-grid-footer-height--mobile-px (d-step-x-px 8.5))

(def dim-interpane-gap               (/ dim-step 2))
(def dim-interpane-gap-px            (px dim-interpane-gap))
(def dim-interitem-gap-px            (px (/ dim-interpane-gap 2)))
(def dim-item-side-pad               (d-step-x-px 2))
(def dim-bottom-reading-space        "33vh")
(def dim-root-pad--mobile-px         dim-grid-halfstep-px)
(def dim-root-pad-bottom--mobile-px  dim-grid-halfstep-px)

(def dim-fs-control--smaller    "13.5px")
(def dim-fs-control--standard   "16px")
(def dim-fs-control--standard+  "18px")
(def dim-fs-content "16px")
(def dim-fs-task  dim-fs-content)
(def dim-fs-subtask  "14px")
(def dim-fs-btn--reg "14px")
(def dim-fs-content--focus-mode "18px")
(def dim-fs-title "32px")
(def dim-fs-control--secondary  "15px")
(def dim-fs-hint  "14px")

(def dim-entry-side-pad          "step x 2"  (d-step-x 2))
(def dim-entry-side-pad--mobile  "step"   (d-step-x 1))
(def dim-entry-side-pad--mobile-px   (px dim-entry-side-pad--mobile))

(def dim-spacing--outmost-pad dim-grid-halfstep-px)

(def dim-w-root__main-px (d-step-x-px 120))
(def dim-w-root__main--slim-px (d-step-x-px 96))

(def dim-w-central__branches "34%")
(def dim-w-central__content "66%")

(def dim-bp-laptop     "1400"  1400)
(def dim-bp-laptop-px  "1400px" (px dim-bp-laptop))

(def dim-bp-wide-screen     "1600"  1600)
(def dim-bp-wide-screen-px  "1600px" (px dim-bp-wide-screen))

(def dim-bp-slim    1100)
(def dim-bp-slim-px
  "for narrow desktop around 1100px
   aspect ratio 12/10"
  (px dim-bp-slim))

(def mq:wider-than-narrow-desktop
  [{:min-width dim-bp-slim-px}])

(def dim-bp-slim-height-px
  "for narrow desktop around 1100px
   aspect ratio 12/10"
  (px (* dim-bp-slim (/ 10 12))))

(def dim-bp-mobile "768"  768)
(def dim-bp-mobile-px "768px (str)"  (px dim-bp-mobile))

(def dim-bp-ipad-width--landscape "1024"  1024)
(def dim-bp-ipad-width--landscape-px "1024px"  "1024px")
(def dim-bp-ipad-height--landscape "768"  768)
(def dim-bp-ipad-height--landscape-px "768px"  "768px")

(def dim-iphone-x-width  375)
(def dim-bp-phones  500)
(def dim-bp-phones-px "500"  (px dim-bp-phones))



(def mq-mobile-header-on
  "media queries when mobile header should be on (mobile mode)"
  [{:max-width dim-bp-slim-px}])

(def mq-mobile-header-off
  "media queries when mobile header should be on (mobile mode)"
  [{:min-width dim-bp-slim-px}])


(def mq-small-laptops
  "media queries for devices smaller than ipad (landscape mode)"
  [{:max-width dim-bp-laptop-px
    :min-width dim-bp-ipad-width--landscape-px
    :min-aspect-ratio "12 / 10"}])

(def mq:theme-light
  "media query for the light theme"
  {:prefers-color-scheme :color-schemes/light})

(def mq:theme-dark
  "media query for the dark theme"
  {:prefers-color-scheme :color-schemes/dark})

(def mq:smaller-than-ipad
  "media queries for devices smaller than ipad (landscape mode)"
  [{:max-width (px (dec dim-bp-ipad-width--landscape))}])

(def mq:lte-ipad--portrait
  "media queries for devices narrower or equal than ipad (portrait mode)"
  [{:max-width (px dim-bp-mobile)}])

(def mq:lt-ipad--portrait
  "media queries for devices narrower than ipad (portrait mode)"
  [{:max-width (px (dec dim-bp-mobile))}])

(def mq:phone-and-smaller
  "media queries for phones and smaller devices (max-width < 500)"
  [{:max-width dim-bp-phones-px}])

(def mq:wider-than-phone
  "media queries for phones and smaller devices (max-width < 500)"
  [{:min-width (px (inc dim-bp-phones))}])

(def mq:smaller-than-iphone-x
  "media queries for phones and smaller devices (max-width < 500)"
  [{:max-width :374px}])

(def mq-narrow-portrait
  {:max-aspect-ratio "6/10"})

(def mq-larger-than-ipad
  "media queries for devices wider than ipad (landscape mode)"
  [{:min-width dim-bp-ipad-width--landscape-px}])

(def mq-larger-than-ipad--diag
  "media queries for devices smaller than ipad (landscape mode)"
  ; not used in client
  [{:min-width dim-bp-ipad-width--landscape-px
    :min-height dim-bp-ipad-height--landscape-px}])

(def mq-fullscreen-branches-on
  "media queries when fullscreen branches should be on (mobile mode) (width <= 768px)"
  [{:max-width dim-bp-mobile-px}])

(def mq:iphone-x-or-wider
  "width >= 375"
  [{:min-width (px dim-iphone-x-width)}])

(def mq:wider-than-ipad-portrait
  "wider than ipad portrait (width > 768px) (mobile tabs off)"
  [{:min-width (px (inc dim-bp-mobile))}])

(def mq:wider-than-ipad-landscape
  "wider than ipad landscape (width > 1024px) (mobile tabs off)"
  [{:min-width (px (inc dim-bp-ipad-width--landscape))}])

(def mq:wider-than-ipad-portrait-but-short
  "Weird window configuration when it's a bit wider than ipad, yet short"
  [{:min-width  (px (inc dim-bp-mobile))
    :max-width  dim-bp-ipad-width--landscape-px
    :max-height (px 750)}])


(def mq:ipad-landscape-or-wider
  "media queries when mobile tabs should be off, and side menu used"
  [{:min-width  (px dim-bp-ipad-width--landscape)}])
; :min-height (px (inc dim-bp-ipad-height--landscape))

(def mq-mobile-tabs-on
  [{:max-width  (px (dec dim-bp-ipad-width--landscape))}
   #_{:min-width  (px dim-bp-ipad-width--landscape)
      :max-aspect-ratio "11/10"}])



(def mq-proper-laptop+widescreen
  "1400px width
   ar 14/10"
  [{:min-width dim-bp-wide-screen-px}
   {:min-width        dim-bp-laptop-px
    :min-aspect-ratio "14 / 10"}])



;;;;; z indices

(def z-root-pane--content     10)
(def z-main-menu--hidden       0)
(def z-main-menu--desktop     11)
(def z-main-menu--open        20)
(def z-mobile-menu-btn        22)
(def z-layers-1               50)
(def z-layers-exit            51)
(def z-root-status            52)
;; a popover belongs to a card, and a card can be on a layer
(def z-popover--scrim         53)
(def z-popover                54)

(def z-central-entities        1)
(def z-central-tf-branches    30)
(def z-central-header         31)
(def z-central-tf-tabs        31)
(def z-central-tabs-mob-menu  33)
(def z-central-tabs-burger--open    (inc z-central-tabs-mob-menu))
(def z-central-day-plan        2)
(def z-central-day-plan--active (inc z-central-tf-tabs))

(def z-slide                  (inc z-central-tf-tabs))
(def z-task-focused           33)
(def z-task-time-input-active 34)
(def z-tf-scale               32)
(def z-root-content--branches (inc z-main-menu--desktop))
