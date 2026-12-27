(ns space-ui.slide-from-behind
  "Reusable slide-from-behind expand/collapse component.

   Renders a top element (always visible, higher z-index) and a body that
   slides down from behind it when expanded. The body uses absolute positioning
   with bottom-anchoring + JS height measurement via ResizeObserver.

   Interface:
     {:sfb/expanded?  boolean
      :sfb/base       hiccup   — always-visible top element
      :sfb/slide-down hiccup   — content revealed on expand
      :sfb/class      string?  — optional extra class on root
      :sfb/duration-ms number? — animation duration (default 300)}"
  (:require [reagent.core :as r]
            [space-ui.comp-attrs :as cfa]
            [space-ui.primitives :as prim]
            [space-ui.style.animations :as anim]))


(def style-rules
  [:.sfb
   {:position :relative}
   [:&__top
    {:position :relative
     :z-index  10}]
   [:&__body
    {:overflow :hidden
     :height   0
     :position :relative
     :z-index  1}]
   [:&__body-inner
    {:position :absolute
     :bottom   0
     :left     0
     :right    0}]])


(defn face [_props]
  (let [atom:body-h    (r/atom 0)
        atom:animating (r/atom false)
        atom:prev-exp  (atom nil)
        atom:ro        (atom nil)
        atom:body-el   (atom nil)
        on-transition-end (fn [_e]
                            (reset! atom:animating false))
        body-ref!      (fn [el]
                         (when-let [old @atom:body-el]
                           (.removeEventListener old "transitionend" on-transition-end))
                         (reset! atom:body-el el)
                         (when el
                           (.addEventListener el "transitionend" on-transition-end)))
        observe!       (fn [el]
                         (when-let [old @atom:ro] (.disconnect old))
                         (when el
                           (let [ro (js/ResizeObserver.
                                      (fn [_entries]
                                        (let [h (.-offsetHeight el)]
                                          (when (not= h @atom:body-h)
                                            (reset! atom:body-h h)))))]
                             (.observe ro el)
                             (reset! atom:ro ro))))]
    (fn [{:keys [:sfb/expanded? :sfb/base :sfb/slide-down :sfb/class :sfb/duration-ms]}]
      (let [dur        (or duration-ms anim/default-slide-down-duration-ms)
            body-h     @atom:body-h
            transition (prim/transition "height" dur anim/default-slide-down-easing)
            _          (when (and (some? @atom:prev-exp) (not= @atom:prev-exp expanded?))
                         (reset! atom:animating true))
            _          (reset! atom:prev-exp expanded?)
            animating? @atom:animating]
        [:div.sfb
         (cfa/data 'space-ui.slide-from-behind/face
                   (when class {:class class}))
         [:div.sfb__top base]
         [:div.sfb__body
          {:ref   body-ref!
           :style (cond-> {:height (if expanded? (str body-h "px") "0px")}
                    animating? (assoc :transition transition))}
          [:div.sfb__body-inner
           {:ref observe!}
           slide-down]]]))))
