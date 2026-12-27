(ns space-ui.progress-bar
  "How much of something is done: a thin bar, the share of it filled. No words to read."
  (:require [garden.stylesheet :as gs]
            [space-ui.comp-attrs :as cfa]
            [space-ui.inputs.checkbox :as checkbox]
            [space-ui.style.color-core :as cc]))


(def ^:private hsl:day
  "The old bar's blue, 200 80% 60% at 0.8. The day has a colour while it is under
   way: it should be pleasant, and keep people going"
  (cc/add cc/hsl-btn-bg-cta-blue {:h -10 :l -3 :a 0.14}))

(def ^:private hsl:day--lod
  "On a light pane the old blue is lost when the theme is blue too"
  (cc/add cc/hsl-btn-bg-cta-blue {:h -10 :l -21 :a 0.14}))

(def style-rules
  (list
    ;; a short one in the ink of the text, at the head of a list
    [:.ui-v4-progress
     {:display       :block
      :width         :56px
      :height        :3px
      :border-radius :1.5px
      :overflow      :hidden
      :background    (cc/->ink 0.14)}]
    [:.ui-v4-progress__fill
     {:display       :block
      :height        :100%
      :border-radius :inherit
      :background    (cc/->ink 0.6)
      ;; it grows in time with the tick that made it grow
      :transition    (str "width " checkbox/complete-ms "ms " checkbox/strike-ease)}]

    ;; one with a colour, along the edge of a pane, as wide as it
    [:.ui-v4-progress--wide
     {:width         :100%
      :height        :4px
      :border-radius :2px
      :overflow      :visible
      :background    (cc/mult hsl:day {:a 0.25})}]
    [".ui-v4-progress--wide > .ui-v4-progress__fill"
     {:background hsl:day
      ;; it glides, and turns gold once: nothing here flashes
      :transition "width .6s ease-out, background-color .8s ease-in-out .3s"}]
    [".ui-v4-pane--lod .ui-v4-progress--wide" {:background (cc/mult hsl:day--lod {:a 0.25})}]
    [".ui-v4-pane--lod .ui-v4-progress--wide > .ui-v4-progress__fill" {:background hsl:day--lod}]
    ;; the old one's gold, 51 100% 69%
    [".ui-v4-progress--wide.ui-v4-progress--done.ui-v4-progress--done > .ui-v4-progress__fill"
     {:background (cc/add cc/hsl-yellow-btn-bg {:h 4 :l 15})}]
    (gs/at-media {:prefers-reduced-motion :reduce}
      [".ui-v4-progress > .ui-v4-progress__fill" {:transition :none}])))

(defn face
  "share is 0 to 100. label and words are for who can't see it: Subtasks done, 2 of 5."
  [{:comp/keys [share label words wide? class]}]
  [:div.ui-v4-progress
   (cfa/data 'space-ui.progress-bar/face
             (cond-> {:class (str (when wide? "ui-v4-progress--wide ")
                                  (when (<= 100 share) "ui-v4-progress--done ")
                                  class)}
               label (assoc :role "progressbar"
                            :aria-label label
                            :aria-valuemin 0
                            :aria-valuemax 100
                            :aria-valuenow (Math/round (double share))
                            :aria-valuetext words
                            :title words)))
   [:span.ui-v4-progress__fill {:style #?(:cljs {:width (str share "%")} :clj (str "width: " (double share) "%"))}]])
