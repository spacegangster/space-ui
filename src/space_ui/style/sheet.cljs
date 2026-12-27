(ns space-ui.style.sheet
  "All the styles of the design system as one text, for a page that has none of its own yet:

     [:style sheet/css]

   A page with its own order takes the style-rules of each component instead."
  (:require [garden.core :as garden]
            [space-ui.burger :as burger]
            [space-ui.fold :as fold]
            [space-ui.form.line :as line]
            [space-ui.inputs.checkbox :as checkbox]
            [space-ui.inputs.checkbox-boolean :as checkbox-boolean]
            [space-ui.inputs.color :as color]
            [space-ui.inputs.date-time-2 :as date-time]
            [space-ui.inputs.radio1 :as radio]
            [space-ui.inputs.select :as select]
            [space-ui.inputs.select-multiple :as select-multi]
            [space-ui.inputs.checkbox-switch :as switch]
            [space-ui.inputs.text :as text]
            [space-ui.link :as link]
            [space-ui.primitives :as prim]
            [space-ui.progress-bar :as progress-bar]
            [space-ui.reset-css :as reset-css]
            [space-ui.style.core-styles :as cs]
            [space-ui.style.icons :as icons]
            [space-ui.style.motion :as motion]))


(def rules
  "The order matters: what is of the panes comes after what is plain."
  (list
    icons/style-rules
    burger/style-rules
    link/style-rules
    text/style-rules
    select/style-rules
    select/style-rules-wrapped
    select-multi/style-rules
    switch/style-rules
    checkbox-boolean/style-rules
    radio/style-rules-buttons
    color/style-rules
    line/style-rules
    date-time/style-rules
    cs/style-rules-ui-v4
    checkbox/style-rules
    progress-bar/style-rules
    fold/style-rules
    motion/keyframes:pop))

(def css
  (str reset-css/reset "\n" (garden/css (prim/walk-compile-hsls rules))))
