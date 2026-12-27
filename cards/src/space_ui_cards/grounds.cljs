(ns space-ui-cards.grounds
  "What the panes lie on. A pane is a tinted glass: which one, and how clear, is asked from
   the gradient under it (space-ui.style.panes)."
  (:require [clojure.string :as str]
            [space-ui.primitives :as prim]
            [space-ui.style.panes :as panes]))


(def grounds
  [{:ground/id :lake :ground/name "Lake" :ground/angle 160
    :ground/colors [{:h 205 :s 38 :l 24} {:h 196 :s 24 :l 40} {:h 38 :s 22 :l 56}]}
   {:ground/id :pine :ground/name "Pine" :ground/angle 155
    :ground/colors [{:h 168 :s 34 :l 18} {:h 150 :s 20 :l 34} {:h 74 :s 24 :l 48}]}
   {:ground/id :ember :ground/name "Ember" :ground/angle 160
    :ground/colors [{:h 262 :s 24 :l 24} {:h 340 :s 28 :l 40} {:h 24 :s 52 :l 56}]}
   {:ground/id :salt :ground/name "Salt" :ground/angle 165
    :ground/colors [{:h 200 :s 52 :l 88} {:h 48 :s 60 :l 92} {:h 20 :s 62 :l 86}]}
   {:ground/id :meadow :ground/name "Meadow" :ground/angle 160
    :ground/colors [{:h 172 :s 40 :l 76} {:h 96 :s 38 :l 82} {:h 52 :s 66 :l 84}]}])

(defn get-ground [id]
  (or (some #(when (= id (:ground/id %)) %) grounds)
      (first grounds)))

(defn pale? [{:ground/keys [colors]}]
  (< 65 (/ (reduce + (map :l colors)) (count colors))))

(assert (= [false false false true true] (map pale? grounds)))

(defn ->pane-style
  "On a pale ground the panes are dark"
  [ground]
  (if (pale? ground) :pane-style/dark-on-light :pane-style/light-on-dark))

(defn ->css [{:ground/keys [angle colors]}]
  (str "linear-gradient(" angle "deg, " (str/join ", " (map prim/hsl-str colors)) ")"))

(defn calc-alpha [ground]
  (panes/calc-alpha (->pane-style ground) (:ground/colors ground)))
