(ns space-ui.tiny.status-led-uiv4
  "Green/amber/gray LED indicator — UI v4 variant.
   Colors aligned with LOD/DOL contrast requirements.
   Offline (not connected) is a small muted gray; error stays saturated
   red-orange; in-progress uses amber; online/valid uses a muted green."
  (:require [space-ui.style.main-mixins :as mm]))


(def style-rules
  [:.status-led-v4
   {:transition    "all .2s ease-in-out"
    :border-radius "50%"
    :flex-shrink   0}
   [:&--fixed
    (mm/size :6px)]

   ;; Idle / not connected — quiet gray, same size as fixed
   [:&--offline
    (mm/size :6px)
    {:background "hsla(40, 6%, 42%, 0.55)"}]

   [:&--error
    (mm/size :16px)
    {:background "hsl(14, 90%, 52%)"}]

   [:&--in-progress
    :&--other
    :&--temporarily-unavailable
    (mm/size :12px)
    {:background "hsl(44, 95%, 52%)"}]

   [:&--online
    :&--valid
    {:background "hsl(130, 55%, 52%)"}]

   ;; Fixed size wins over status size mods when both are present
   ["&.status-led-v4--fixed"
    (mm/size :6px)]])


(defn face
  "Green/yellow/red LED indicator — UI v4 variant.

   line-status – keyword or string suffix"
  [line-status title]
  [:div.status-led-v4
   {:class (str "status-led-v4--" (name line-status))
    :title title}])

(defn face--static
  "Green/yellow/red LED indicator, fixed size — UI v4 variant."
  [line-status title]
  [:div.status-led-v4.status-led-v4--fixed
   {:class (str "status-led-v4--" (name line-status))
    :title title}])
