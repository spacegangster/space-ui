(ns space-ui.style.spacings
  (:require [clojure.string :as str]
            [space-ui.primitives :as prim]))

(def dist-0-5 4)
(def dist-1 8)
(def dist-1-5 12)
(def dist-2 16)
(def dist-2-5 20)
(def dist-3 24)
(def dist-4 32)
(def dist-5 40)
(def dist-6 48)
(def dist-7 56)
(def dist-8 64)
(def dist-10 80)
(def dist-13 104)
(def dist-17 136)

(def dist:0-5step-px "4px")
(def dist:1step-px "8px")
(def dist:1step-5-px "12px")
(def dist:2step-px "16px")
(def dist:2-5step-px "20px")
(def dist:3step-px "24px")
(def dist:4step-px "32px")
(def dist:5step-px "40px")
(def dist:6step-px "48px")
(def dist:7step-px "56px")
(def dist:8step-px "64px")
(def dist:10step-px "80px")
(def dist:14step-px "112px")
(def dist:16step-px "128px")
(def dist:18step-px "144px")
(def dist:20step-px "160px")

(def dists
  [dist-0-5
   dist-1
   dist-1-5
   dist-2
   dist-2-5
   dist-3
   dist-5
   dist-4
   dist-6
   dist-7
   dist-8
   dist-10
   dist-13
   dist-17])

(def standard-input-height dist-5)
(def standard-input-height-px dist:5step-px)


(def gap:tight
  "Semantic spacing alias: named purpose for common gap / padding choices so components don't guess.

  Gaps — between sibling elements. 8px — icon + label, tightly coupled pairs."
  dist-1)

(def gap:related
  "16px — items in a group, form lines."
  dist-2)

(def gap:section
  "24px — sections within a component."
  dist-3)

(def gap:layout
  "32px — between major layout areas."
  dist-4)

(def gap:page
  "48px — between page-level blocks."
  dist-6)

(def gap:tight-px
  "Pixel string for gap:tight (8px)."
  dist:1step-px)

(def gap:related-px
  "Pixel string for gap:related (16px)."
  dist:2step-px)

(def gap:section-px
  "Pixel string for gap:section (24px)."
  dist:3step-px)

(def gap:layout-px
  "Pixel string for gap:layout (32px)."
  dist:4step-px)

(def gap:page-px
  "Pixel string for gap:page (48px)."
  dist:6step-px)

(def pad:control
  "Padding — inside components. 8px — inner padding on compact controls.

  Common padding pairs [vertical horizontal] as px strings via sc/d-step-x-px:
  pad:row       = (sc/d-step-x-px 1   4)   => \"8px 32px\"  — standard padded row
  pad:row-snug  = (sc/d-step-x-px 1   1.5) => \"8px 12px\"  — compact/task row
  pad:card      = (sc/d-step-x-px 2   4)   => \"16px 32px\" — card inner
  pad:modal     = (sc/d-step-x-px 3   4)   => \"24px 32px\" — modal inner
  pad:panel     = (sc/d-step-x-px 4   4)   => \"32px 32px\" — large form panel"
  dist-1)

(def pad:control-px
  "Pixel string for pad:control (8px)."
  dist:1step-px)

(def h:control
  "Heights — standard component heights. 40px — buttons, inputs."
  dist-5)

(def h:control-px
  "Pixel string for h:control (40px)."
  dist:5step-px)

(def h:row
  "48px — standard row (menu item, task top row, padded row)."
  dist-6)

(def h:row-px
  "Pixel string for h:row (48px)."
  dist:6step-px)


(defn join
  "Join spacing values into one space-separated string; each value passed through prim/autopx."
  [& spacings]
  (str/join " " (mapv prim/autopx spacings)))
(assert (= "4px 8px 0px" (join 4 8 0)))


(defn produce-classes
  "For each distance in dists, emit a Garden-style rule [\".className-N\" {prop \"Npx\"}]."
  [class-name prop]
  (for [x dists]
    [(str "." class-name "-" x)
     {prop (str x "px")}]))

(def margins-classes
  "Margin utility classes: mt-, mb-, mr-, ml- over dists."
  (list
    (produce-classes "mt" :margin-top)
    (produce-classes "mb" :margin-bottom)
    (produce-classes "mr" :margin-right)
    (produce-classes "ml" :margin-left)))
