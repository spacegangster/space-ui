(ns space-ui-cards.cards
  "The cards, in reading order. A card is a name, words about it, the code to write, and the
   thing itself, a function of the pane-style it stands on."
  (:require [clojure.string :as str]
            [reagent.core :as rc]
            [space-ui.burger :as burger]
            [space-ui.button :as btn]
            [space-ui.fold :as fold]
            [space-ui.icons :as icons]
            [space-ui.icons-lined :as icons-lined]
            [space-ui.inputs.checkbox :as checkbox]
            [space-ui.inputs.checkbox-switch :as switch]
            [space-ui.inputs.radio-pill-group :as radio-pills]
            [space-ui.inputs.select :as select]
            [space-ui.inputs.select-multiple :as select-multi]
            [space-ui.inputs.text :as text]
            [space-ui.link :as link]
            [space-ui.primitives :as prim]
            [space-ui.progress-bar :as progress-bar]
            [space-ui.style.color-core :as cc]
            [space-ui.style.core-styles :as cs]
            [space-ui.style.spacings :as spacings]))


;;; Light ;;;

(defn- light-pane [pane-style mod title when-used]
  [:div.lit {:class (str (cs/calc-pane-class pane-style) " lit--" mod)}
   [:span.lit__name title]
   [:span.lit__when when-used]])

(defn- light [pane-style]
  [:div.stack
   [light-pane pane-style "rest" "At rest" "point at it"]
   [light-pane pane-style "pointed" "Pointed at" "the pointer is over it"]
   [light-pane pane-style "edited" "Edited" "something in it is being written"]
   [light-pane pane-style "chosen" "Chosen" "the current one of a list"]])

(defn- bulb [_pane-style]
  (let [atom:on?   (rc/atom true)
        atom:done? (rc/atom false)]
    (fn [_pane-style]
      [:div.stack
       [:div.bulb-row {:class     (str (cs/calc-pane-class :pane-style/dark-on-light) " bulb-pane")
                       :data-bulb (when @atom:on? "on")}
        [checkbox/face {:comp/checked? @atom:done?
                        :comp/label    (if @atom:done? "Reopen" "Mark done")
                        :comp/on-click #(swap! atom:done? not)}]
        [:input.bare {:default-value "Write here, and the lamp comes on"
                      :aria-label    "A row to write in"}]]
       [:label.with-switch
        [switch/face {:comp/value            true
                      :comp/css-class        "ui-v4-input ui-v4-input--lod"
                      :comp/on-change--value #(reset! atom:on? %)}]
        "The lamp"]])))


;;; Colour, space, type ;;;

(def ^:private swatches
  [["hsl-text-base-lod" cc/hsl-text-base-lod "Text on a dark pane"]
   ["hsl-text-base-dol" cc/hsl-text-base-dol "Text on a light pane"]
   ["hsl-btn-bg-cta-2--dol" cc/hsl-btn-bg-cta-2--dol "The one thing to press, light pane"]
   ["hsl-btn-bg-cta-blue-2" cc/hsl-btn-bg-cta-blue-2 "The same, dark pane"]
   ["hsl-bulb" cc/hsl-bulb "A lamp"]
   ["hsl-yellow-btn-bg" cc/hsl-yellow-btn-bg "All done"]
   ["hsl-state-success" cc/hsl-state-success "Went well"]
   ["hsl-state-warning" cc/hsl-state-warning "Look at this"]
   ["hsl-state-error" cc/hsl-state-error "Went wrong"]])

(defn- colours [_]
  [:ul.swatches
   (for [[token hsl used-for] swatches]
     ^{:key token}
     [:li.swatch
      [:span.swatch__colour {:style {:background (prim/hsl-str hsl)}}]
      [:span used-for]
      [:code token]])])

(defn- ink [_]
  [:div.inks
   (for [alpha [0.99 0.75 0.6 0.24 0.14]]
     ^{:key alpha}
     [:div.ink
      [:span.ink__letter {:style {:color (cc/->ink alpha)}} "Aa"]
      [:code alpha]])])

(def ^:private steps
  [[4 "half a step, where 8 is too much"]
   [8 "an icon and its word"]
   [16 "things that belong together"]
   [24 "one group and the next"]
   [40 "a control is this tall"]
   [64 "one part of the page and the next"]])

(defn- spacing [_]
  [:dl.steps
   (for [[px used-for] steps]
     ^{:key px}
     [:<>
      [:dt px]
      [:dd [:span.steps__bar {:style {:width px}}] used-for]])])

(defn- corners [_]
  [:div.corners
   (for [[token {:keys [border-radius]} used-for] [["radius:md" cs/radius:md "buttons, fields"]
                                                   ["radius:check" cs/radius:check "a checkbox"]
                                                   ["radius:lg" cs/radius:lg "panes"]]]
     ^{:key token}
     [:div.corner
      [:span.corner__shape {:style {:border-radius (name border-radius)}}]
      [:span (str (name border-radius) ", " used-for)]
      [:code token]])])

(defn- type-scale [_]
  [:div.type-scale
   [:p.t-display "Forty eight, light"]
   [:p.t-heading-lg "Thirty two, light"]
   [:p.t-heading-md "Twenty four, light"]
   [:p.t-heading-sm "Twenty, light"]
   [:p.t-body "Sixteen is for reading. The lines are half as high again, and no wider than an eye goes without losing its place."]
   [:p.t-body-sm "Fourteen says what is beside the point, and names the controls."]
   [:p.t-caption "Twelve is for times and small print."]])


;;; Things to press ;;;

(defn- buttons [pane-style]
  [:div.row
   [btn/cta-blue {:btn/label "Send" :comp/pane-style pane-style}]
   [btn/plain {:btn/label "Save a draft" :comp/pane-style pane-style}]
   [btn/textual {:btn/label "Not now" :comp/pane-style pane-style}]
   [btn/icon :icons/edit {:icon/size 24 :icon/line :line/bold :btn/title "Edit" :comp/pane-style pane-style}]
   [btn/icon :icons/archive-box {:icon/size 24 :btn/title "Archive" :comp/pane-style pane-style}]])

(defn- links [_]
  [:div.row
   [link/inline {:link/label "In a line of text" :href "#links" :link/href "#links"}]
   [link/box {:comp/label "With an icon" :comp/icon :icons/external :comp/icon-size 16 :comp/href "#links"}]])

(defn- burger-card [_]
  (let [atom:open? (rc/atom false)]
    (fn [_]
      [burger/face {:comp/open?    @atom:open?
                    :comp/title    "Menu"
                    :comp/on-click #(swap! atom:open? not)}])))


;;; Things to fill in ;;;

(defn- text-card [pane-style]
  [:label.field
   [:span "Name"]
   [text/face {:comp/value       ""
               :comp/input-type  :input.type/text
               :comp/placeholder "As your friends say it"
               :comp/css-class   (cs/calc-input-class pane-style :input.type/text)}]])

(defn- select-card [pane-style]
  [:label.field
   [:span "Where to"]
   [select/face-wrapped
    {:comp/default-value :sea
     :comp/css-class     (cs/calc-input-class pane-style :input.type/select)
     :comp/options       [{:option/value :sea :option/label "The sea"}
                          {:option/value :hills :option/label "The hills"}
                          {:option/value :home :option/label "Home, by the long road"}]}]])

(defn- one-of [_]
  (let [atom:value (rc/atom :week)]
    (fn [pane-style]
      [radio-pills/face
       {:comp/name      "one-of"
        :comp/value     @atom:value
        :comp/options   [{:option/value :day :option/label "Day"}
                         {:option/value :week :option/label "Week"}
                         {:option/value :month :option/label "Month"}]
        :comp/css-class (cs/calc-input-class pane-style :input.type/select-multi)
        :comp/mods      (cs/calc-input-mods pane-style)
        :comp/on-change (fn [^js e] (reset! atom:value (keyword (.. e -target -value))))}])))

(defn- some-of [_]
  (let [atom:value (rc/atom #{:tue :sat})]
    (fn [pane-style]
      [select-multi/face
       {:comp/name             "some-of"
        :comp/value            @atom:value
        :comp/options          (for [day ["Mon" "Tue" "Wed" "Thu" "Fri" "Sat" "Sun"]]
                                 {:option/value (keyword (str/lower-case day)) :option/label day})
        :comp/css-class        (cs/calc-input-class pane-style :input.type/select-multi)
        :comp/mods             (cs/calc-input-mods pane-style)
        :comp/on-change--value #(reset! atom:value %)}])))

(defn- switch-card [pane-style]
  [:label.with-switch
   [switch/face {:comp/value     true
                 :comp/css-class (cs/calc-input-class pane-style)}]
   "Wake me for the sunrise"])


;;; Done ;;;

(def ^:private packing ["Tent and pegs" "Matches, dry ones" "The good knife" "Something to read"])

(defn- checklist [_]
  (let [atom:done (rc/atom #{0})]
    (fn [_]
      (let [done  @atom:done
            total (count packing)]
        [:div.stack
         [progress-bar/face {:comp/share (* 100 (/ (count done) total))
                             :comp/label "Packed"
                             :comp/words (str (count done) " of " total)}]
         [:ul.checklist
          (for [[idx words] (map-indexed vector packing)
                :let [done? (contains? done idx)]]
            ^{:key idx}
            [:li
             [checkbox/face {:comp/checked? done?
                             :comp/label    (str (if done? "Unpack: " "Packed: ") words)
                             :comp/on-click #(swap! atom:done (if done? disj conj) idx)}]
             [:span words]])]]))))

(defn- fill-mark [_]
  (let [atom:rang? (rc/atom false)]
    (fn [_]
      [:div.row
       [checkbox/face {:comp/checked? @atom:rang?
                       :comp/mark     :mark/fill
                       :comp/label    (if @atom:rang? "Arm it again" "It rang")
                       :comp/on-click #(swap! atom:rang? not)}]
       [:span "An alarm rang, or it did not"]])))

(defn- wide-bar [_]
  (let [atom:share (rc/atom 40)]
    (fn [pane-style]
      [:div.stack
       [progress-bar/face {:comp/share @atom:share :comp/wide? true
                           :comp/label "The day" :comp/words (str @atom:share " percent")}]
       [:div.row
        [btn/plain {:btn/label "Do a bit more" :comp/pane-style pane-style
                    :btn/on-click #(swap! atom:share (fn [share] (if (= 100 share) 0 (+ share 20))))}]]])))


;;; Motion ;;;

(defn- fold-card [_]
  (let [atom:open? (rc/atom false)]
    (fn [pane-style]
      [:div.stack
       [:div.row
        [btn/plain {:btn/label       (if @atom:open? "Fold it" "Unfold it")
                    :btn/attrs       {:aria-expanded @atom:open?}
                    :comp/pane-style pane-style
                    :btn/on-click    #(swap! atom:open? not)}]]
       [fold/face {:fold/open? @atom:open?}
        [:p.t-body "It slides both ways, and turns around half way if you change your mind."]]])))

(defn- pop-card [_]
  (let [atom:times (rc/atom 0)]
    (fn [pane-style]
      [:div.stack
       [:div.row
        [btn/plain {:btn/label "Again" :comp/pane-style pane-style :btn/on-click #(swap! atom:times inc)}]]
       ^{:key @atom:times}
       [:p.pop.t-body "It arrives from in front of the page, out of the corner it was opened at."]])))


;;; Icons ;;;

(def ^:private icon-ids
  "The older drawings, without a line, are Lightpad's and not shown"
  (sort (into (set (keys icons-lined/icons)) (keys icons/icons--line))))

(defn- all-icons [_]
  (let [atom:query (rc/atom "")]
    (fn [pane-style]
      (let [query (str/lower-case (str/trim @atom:query))
            found (filter #(str/includes? (name %) query) icon-ids)]
        [:div.stack
         [:input {:type        "search"
                  :class       (cs/calc-input-class pane-style :input.type/text)
                  :placeholder "arrow, close, repeat"
                  :aria-label  "Find an icon"
                  :on-change   (fn [^js e] (reset! atom:query (.. e -target -value)))}]
         [:p.t-body-sm {:role "status"} (if (seq found) (str (count found) " icons") "None by that name")]
         [:ul.icons
          (for [id found]
            ^{:key id} [:li {:title (str id)}
              [:div {:style {:display "flex" :gap "16px"}}
               [icons/icon id {:icon/size 24 :icon/line :line/fine}]
               [icons/icon id {:icon/size 24 :icon/line :line/bold}]]
              [:code (name id)]])]]))))


;;; The list ;;;

(def groups
  [{:group/id "light" :group/name "Light"
    :group/about "A pane is tinted glass over a gradient. It never gets a border or a darker fill to say something: a light is laid over it."
    :group/cards
    [{:card/id "states" :card/name "A pane, lit"
      :card/about "The same three lights on a light pane and on a dark one. They fade in, since each is one colour."
      :card/code "[\".row:hover\" cc/mixin:pane-lit]\n[\".row:focus-within\" cc/mixin:pane-edited]\n[\".row--current\" cc/mixin:pane-chosen]"
      :card/bare? true :card/face light}
     {:card/id "bulb" :card/name "The lamp"
      :card/about "A small surprise for a dark pane: its checkbox is an incandescent lamp and warms the row being written. Lightpad lights it one time in ten."
      :card/code "(bulb/build-rules\n  {:bulb/pane   \".my-row\"\n   :bulb/centre \"26px 22px\"})"
      :card/bare? true :card/face bulb}]}

   {:group/id "colour" :group/name "Colour"
    :group/about "Nearly everything is one warm hue, 40. What stands on a pane takes its ink from the pane, so the same rule serves a light one and a dark one."
    :group/cards
    [{:card/id "ink" :card/name "Ink" :card/about "One ink in different strengths, instead of greys."
      :card/code "{:color (cc/->ink 0.75)}" :card/face ink}
     {:card/id "accents" :card/name "Accents" :card/about "Few, and each with one meaning. They are maps, so they can be calculated with."
      :card/code "(cc/add cc/hsl-bulb {:l 5})\n(cc/mult cc/hsl-bulb {:a 0.5})" :card/face colours}]}

   {:group/id "measure" :group/name "Measure"
    :group/about "A grid of 8, or its half. Space does the work of lines: there are none between things on a pane."
    :group/cards
    [{:card/id "spacing" :card/name "Space" :card/about "Named by what it is between, so nobody has to guess."
      :card/code "{:gap spacings/gap:related-px}" :card/face spacing}
     {:card/id "corners" :card/name "Corners" :card/about "What lies inside is never rounder than what holds it."
      :card/code "[:.my-pane cs/radius:lg]" :card/face corners}
     {:card/id "type" :card/name "Type" :card/about "The system's own letters. Titles are large and light, never bold."
      :card/code "[:.my-title fonts/type:heading-md]" :card/face type-scale}]}

   {:group/id "press" :group/name "To press"
    :group/about "What has a fill glows under the pointer and for the keyboard. Bare words and icons go from 0.7 to 0.95. Nothing draws a ring."
    :group/cards
    [{:card/id "buttons" :card/name "Buttons" :card/about "Blue is for the one thing the page is for."
      :card/code "[btn/cta-blue {:btn/label \"Send\"}]\n[btn/plain {:btn/label \"Save a draft\"}]\n[btn/icon :icons/edit {:icon/line :line/bold}]" :card/face buttons}
     {:card/id "links" :card/name "Links" :card/about "In a text, or as a box with an icon."
      :card/code "[link/box\n {:comp/label \"With an icon\"\n  :comp/icon  :icons/external\n  :comp/icon-size 16\n  :comp/href  \"/there\"}]" :card/face links}
     {:card/id "burger" :card/name "Burger" :card/about "The menu of a small screen. It turns into a cross."
      :card/code "[burger/face {:comp/open? open?}]" :card/face burger-card}]}

   {:group/id "fill-in" :group/name "To fill in"
    :group/about "Every input takes one map with namespaced keys, and hands back a value or an event, as you like."
    :group/cards
    [{:card/id "text" :card/name "Text" :card/about "With parsing, formatting and checking if you need them."
      :card/code "[text/face\n {:comp/value \"\"\n  :comp/on-change--value save!}]" :card/face text-card}
     {:card/id "select" :card/name "Select" :card/about "The system's own list, which every phone knows how to show."
      :card/code "[select/face-wrapped\n {:comp/options\n  [{:option/value :sea\n    :option/label \"The sea\"}]}]" :card/face select-card}
     {:card/id "one-of" :card/name "One of a few" :card/about "The chosen one is clear glass, a little warmer. Not blue: blue is for doing."
      :card/code "[radio-pill-group/face\n {:comp/value   :week\n  :comp/options options}]" :card/face one-of}
     {:card/id "some-of" :card/name "Some of a few" :card/about "The same glass. The value is a set."
      :card/code "[select-multiple/face\n {:comp/value #{:tue :sat}}]" :card/face some-of}
     {:card/id "switch" :card/name "Switch" :card/about "On or off, at once, with nothing to save."
      :card/code "[checkbox-switch/face\n {:comp/value true}]" :card/face switch-card}]}

   {:group/id "done" :group/name "Done"
    :group/about "Finishing a thing is one gesture: the tick and all that goes with it start together and end together, in 360 ms."
    :group/cards
    [{:card/id "checkbox" :card/name "Checkbox and progress" :card/about "A pen writes the tick, and the bar over the list grows in time with it. Tick one."
      :card/code "[checkbox/face\n {:comp/checked? done?\n  :comp/label    \"Mark done\"\n  :comp/on-click toggle!}]" :card/face checklist}
     {:card/id "fill" :card/name "A mark that fills" :card/about "For what has nothing to tick off."
      :card/code "{:comp/mark :mark/fill}" :card/face fill-mark}
     {:card/id "wide" :card/name "A wide bar" :card/about "Along the edge of a pane. It is blue on the way and gold once, at the end."
      :card/code "[progress-bar/face\n {:comp/share 40\n  :comp/wide? true}]" :card/face wide-bar}]}

   {:group/id "motion" :group/name "Motion"
    :group/about "What opens comes from somewhere and goes back there. Short, and still for those who asked for less motion."
    :group/cards
    [{:card/id "fold" :card/name "Fold" :card/about "For what opens under a row."
      :card/code "[fold/face {:fold/open? open?}\n [:p \"…\"]]" :card/face fold-card}
     {:card/id "pop" :card/name "Pop" :card/about "For what opens over the page, 100 ms."
      :card/code "[:.my-popover motion/mixin:pop-in]" :card/face pop-card}]}

   {:group/id "icons" :group/name "Icons"
    :group/about "Thin lines on one square. They take the ink of the pane they are on."
    :group/cards
    [{:card/id "all-icons" :card/name "All of them" :card/about "All in one hand, on a grid of 24, with two lines: fine on the left, bold on the right. Point at one for its whole name."
      :card/code "[icons/icon :icons/repeat\n {:icon/line :line/fine}]\n\n[icons/icon :icons/repeat\n {:icon/line :line/bold}]" :card/face all-icons}]}])

(assert (apply distinct? (mapcat #(cons (:group/id %) (map :card/id (:group/cards %))) groups)))

(defn get-card [id]
  (some #(when (= id (:card/id %)) %) (mapcat :group/cards groups)))
