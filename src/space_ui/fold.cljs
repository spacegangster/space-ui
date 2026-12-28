(ns space-ui.fold
  "Content that opens under a row and closes back under it:
   it slides both ways, and a change of mind half way turns it around. It is there only
   while it shows, and what is on the page already when the page comes does not move.

     [fold/face {:fold/open? open?} content]

   :fold/still? changes at once, for a list that is narrowed while one types.
   Needs `style-rules` once on the page."
  (:require [garden.stylesheet :as gs]
            [reagent.core :as rc]
            [reagent.dom :as rdom]
            [space-ui.bem :as bem]
            [space-ui.comp-attrs :as cfa]
            [space-ui.primitives :as prim]
            [space-ui.style.animations :as anim]))


(def style-rules
  (list
    [:.fold
     {:display            :grid
      :grid-template-rows "0fr"
      :opacity            0
      :transition         (prim/transitions
                            ["grid-template-rows" anim/fold-duration-ms anim/default-slide-down-easing]
                            ["opacity" anim/fold-duration-ms anim/default-slide-down-easing])}
     [:&--open
      {:grid-template-rows "1fr"
       :opacity            1}]
     [:&--still {:transition :none}]
     ;; held at its bottom edge: it comes out from under the row above
     [:&__inner
      {:display         :flex
       :flex-direction  :column
       :justify-content :flex-end
       :min-width       0
       :min-height      0
       :overflow        :hidden}
      [">*" {:flex :none}]]]
    ;; only the slide is cut: once open, a control's glow goes over the edge
    [".fold--settled > .fold__inner" {:overflow :visible}]
    (gs/at-media {:prefers-reduced-motion :reduce}
      [:.fold {:transition :none}])))


(defn calc-phase
  "phase: :phase/closed is not on the page, :phase/entering is there and has no height yet,
   :phase/open is opening, :phase/settled has opened, :phase/leaving is on its way out."
  [phase open? still?]
  (cond
    (and open? still?)         :phase/settled
    (and open? (= :phase/leaving phase)) :phase/open
    open?                      (if (= :phase/closed phase) :phase/entering phase)
    still?                     :phase/closed
    (= :phase/closed phase)    :phase/closed
    (= :phase/entering phase)  :phase/closed
    :else                      :phase/leaving))

(assert (= :phase/entering (calc-phase :phase/closed true false)))
(assert (= :phase/settled (calc-phase :phase/closed true true)))
(assert (= :phase/open (calc-phase :phase/leaving true false)))
(assert (= [:phase/open :phase/settled] (map #(calc-phase % true false) [:phase/open :phase/settled])))
(assert (= [:phase/leaving :phase/leaving] (map #(calc-phase % false false) [:phase/open :phase/settled])))


(defn face [{:fold/keys [open?]} _content]
  (let [atom:phase   (rc/atom (if open? :phase/settled :phase/closed))
        atom:content (volatile! nil) ; what is on its way out has no new content
        atom:still?  (volatile! nil)
        atom:timer   (volatile! nil)
        go!          (fn [phase]
                       (js/clearTimeout @atom:timer)
                       (reset! atom:phase phase)
                       (when-let [next-phase ({:phase/open    :phase/settled
                                               :phase/leaving :phase/closed} phase)]
                         (vreset! atom:timer
                                  (js/setTimeout #(reset! atom:phase next-phase)
                                                 anim/fold-duration-ms))))
        step!        (fn [this]
                       (let [{:fold/keys [open? still?]} (rc/props this)
                             ;; the change that ends the stillness is a part of it
                             calm?  (or still? @atom:still?)
                             phase  @atom:phase
                             phase+ (calc-phase phase open? calm?)]
                         (vreset! atom:still? still?)
                         (when (not= phase phase+)
                           (go! phase+))
                         (when (= :phase/entering phase)
                           ;; the browser has to have seen it closed
                           (some-> ^js (rdom/dom-node this) .-offsetHeight)
                           (go! (if open? :phase/open :phase/closed)))))]
    (rc/create-class
      {:display-name           "Fold"
       :component-did-mount    (fn [this] (vreset! atom:still? (:fold/still? (rc/props this))))
       :component-did-update   step!
       :component-will-unmount #(js/clearTimeout @atom:timer)
       :reagent-render
       (fn [{:fold/keys [open? still?]} content]
         (let [phase @atom:phase]
           (when open? (vreset! atom:content content))
           (when-not (= :phase/closed phase)
             [:div
              (cfa/data 'space-ui.fold/face
                        (cond-> {:class (bem/bem-str :fold {:open    (contains? #{:phase/open :phase/settled} phase)
                                                            :settled (= :phase/settled phase)
                                                            :leaving (= :phase/leaving phase)
                                                            :still   still?})}
                          (= :phase/leaving phase) (assoc :inert "")))
              [:div.fold__inner @atom:content]])))})))
