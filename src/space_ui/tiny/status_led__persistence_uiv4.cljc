(ns space-ui.tiny.status-led--persistence-uiv4
  "Persistence-state LED indicator — UI v4 variant.
   Colors aligned with LOD/DOL contrast; same semantic as status-led--persistence."
  (:require [space-ui.style.main-mixins :as mm]
            [space-ui.style.animations :as animations]))


(def style-rules
  [:.status-led-p-v4
   {:transition    "all .2s ease-in-out"
    :border-radius "50%"}
   (mm/size 6 8)

   [:&--error
    (mm/size 8 8)
    {:background "hsl(14, 90%, 52%)"}]

   [:&--in-progress
    (mm/size 6 8)
    {:background "hsl(44, 95%, 52%)"}]

   [:&--valid
    {:background "hsl(130, 55%, 52%)"}
    (animations/one-fill :keyframes/bg--green-out 3000)]])


(defn face
  "Persistence-state LED indicator — UI v4 variant.

   line-status – keyword or string suffix"
  [line-status title]
  [:div.status-led-p-v4
   {:class (str "status-led-p-v4--" (name line-status))
    :title title}])
