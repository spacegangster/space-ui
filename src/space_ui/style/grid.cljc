(ns space-ui.style.grid
  "Grid props helpers like repeat"
  (:refer-clojure :exclude (repeat))
  (:require [space-ui.primitives :as prim]))

(defn repeat [unit-num unit-def]
  (str "repeat(" unit-num ", " (prim/autopx unit-def) ")"))
