(ns space-ui.icons-lined
  "The interface's icons in one hand: a grid of 24, round ends, one rounding, and a line that
   space-ui.icons/icon sets by :icon/line. Those of its older drawings that are uneven, drawn anew.
   A screen moves over by asking for a line; without one it gets the drawing of icons-older.")

(defn- s24 [& body]
  (into [:svg {:xmlns           "http://www.w3.org/2000/svg"
               :viewBox         "0 0 24 24"
               :fill            "none"
               :stroke          "currentColor"
               :stroke-width    1.7
               :stroke-linecap  "round"
               :stroke-linejoin "round"}]
        body))

(defn- fill
  "Painted inside as well: on the root, so that a style of the ink reaches it"
  [svg]
  (assoc-in svg [1 :fill] "currentColor"))

(defn- path [d] [:path {:d d}])
(defn- circle [r] [:circle {:cx 12 :cy 12 :r r}])

(def ^:private d:sheet
  "M13.4 3.8H7a1.8 1.8 0 0 0-1.8 1.8v12.8A1.8 1.8 0 0 0 7 20.2h10a1.8 1.8 0 0 0 1.8-1.8V9.2ZM13.4 3.8v3.6a1.8 1.8 0 0 0 1.8 1.8h3.6")

(def ^:private star-points
  "12,4 14.3,9.4 20.2,9.9 15.7,13.8 17.1,19.6 12,16.5 6.9,19.6 8.3,13.8 3.8,9.9 9.7,9.4")

(def globe
  (s24 (circle 8.2)
       (path "M3.8 12h16.4M12 3.8c2.5 2.7 3.7 5.5 3.7 8.2s-1.2 5.5-3.7 8.2c-2.5-2.7-3.7-5.5-3.7-8.2s1.2-5.5 3.7-8.2Z")))

(def sign-out
  (s24 (path "M10.2 4.6H6.8A1.4 1.4 0 0 0 5.4 6v12a1.4 1.4 0 0 0 1.4 1.4h3.4M13.2 12h7.2M17.2 8.2 21 12l-3.8 3.8")))

(def icons
  {:icons/add                  (s24 (path "M12 4.6v14.8M4.6 12h14.8"))
   :icons/close                (s24 (path "M5.8 5.8l12.4 12.4M18.2 5.8 5.8 18.2"))
   :icons/task-checkmark       (s24 (path "M4.6 12.8l4.8 4.8L19.4 7"))
   :icons/chevron-down         (s24 (path "M5.6 8.8 12 15.2l6.4-6.4"))
   :icons/chevron-up           (s24 (path "M5.6 15.2 12 8.8l6.4 6.4"))
   :icons/chevron-left         (s24 (path "M15.2 5.6 8.8 12l6.4 6.4"))
   :icons/chevron-right        (s24 (path "M8.8 5.6 15.2 12l-6.4 6.4"))
   :icons/triangle-down-filled (fill (s24 (path "M7 9.6h10l-5 5.6Z")))
   :icons/arrow-down-dashed    (s24 (path "M12 3.8v2.4M12 9.4v10.8M5.8 14l6.2 6.2 6.2-6.2"))
   :icons/arrow-left-dashed    (s24 (path "M20.2 12h-2.4M14.6 12H3.8M10 5.8 3.8 12l6.2 6.2"))
   :icons/arrow-right-dashed   (s24 (path "M3.8 12h2.4M9.4 12h10.8M14 5.8l6.2 6.2-6.2 6.2"))
   :icons/share                (s24 (path "M12 14.6V3.8M8 7.6l4-3.8 4 3.8M7.4 10.8h-.8a1.8 1.8 0 0 0-1.8 1.8v5.8a1.8 1.8 0 0 0 1.8 1.8h10.8a1.8 1.8 0 0 0 1.8-1.8v-5.8a1.8 1.8 0 0 0-1.8-1.8h-.8"))
   :icons/sign-out-2           sign-out
   :icons/reload               (s24 (path "M19.1 9.2a7.6 7.6 0 1 0 .5 2.8M19.6 4.8v4.4h-4.4"))
   :icons/repeat               (s24 (path "M5 11V9a2.4 2.4 0 0 1 2.4-2.4h11.8M16.2 3.6l3 3-3 3M19 13v2a2.4 2.4 0 0 1-2.4 2.4H4.8M7.8 20.4l-3-3 3-3"))
   :icons/reset                (s24 (circle 8.2) (path "M6.2 6.2l11.6 11.6"))
   :icons/expand               (s24 (path "M9.4 9.4l-5-5M4.4 8.6V4.4h4.2M14.6 9.4l5-5M15.4 4.4h4.2v4.2M14.6 14.6l5 5M19.6 15.4v4.2h-4.2M9.4 14.6l-5 5M8.6 19.6H4.4v-4.2"))
   :icons/fullscreen           (s24 (path "M4.6 9V6.6a2 2 0 0 1 2-2H9M15 4.6h2.4a2 2 0 0 1 2 2V9M19.4 15v2.4a2 2 0 0 1-2 2H15M9 19.4H6.6a2 2 0 0 1-2-2V15"))
   :icons/add-note             (s24 (path d:sheet) (path "M12 11.6v5.2M9.4 14.2h5.2"))
   :icons/note                 (s24 (path d:sheet) (path "M8.6 13h6.8M8.6 16.4h4.4"))
   :icons/add-tag              (s24 (path "M6.2 8.4 12 4l5.8 4.4v9.8a2 2 0 0 1-2 2H8.2a2 2 0 0 1-2-2ZM12 10.8v6M9 13.8h6"))
   :icons/branches             (s24 (circle 8.2) (path "M12 20.2V7M12 15.6l-4-4M12 13l3.8-3.8"))
   :icons/calendar             (s24 [:rect {:x 4 :y 5.2 :width 16 :height 14.8 :rx 1.8}]
                                    (path "M4 10h16M8.4 3.6v3.2M15.6 3.6v3.2M8.4 13.6h.01M12 13.6h.01M15.6 13.6h.01M8.4 16.8h.01M12 16.8h.01"))
   :icons/edit                 (s24 (path "M4.4 19.6l.9-4.1L15.9 4.9a1.9 1.9 0 0 1 2.7 0l.5.5a1.9 1.9 0 0 1 0 2.7L8.5 18.7ZM13.8 7l3.2 3.2"))
   :icons/eraser               (s24 (path "M9.2 19.6l-4.5-4.5a1.8 1.8 0 0 1 0-2.6l7.9-7.9a1.8 1.8 0 0 1 2.6 0l4.6 4.6a1.8 1.8 0 0 1 0 2.6L12 19.6ZM8.6 8.6l7.2 7.2M12 19.6h7.8"))
   :icons/lock                 (s24 [:rect {:x 5.2 :y 10.6 :width 13.6 :height 9.6 :rx 1.8}]
                                    (path "M8.2 10.6V7.6a3.8 3.8 0 0 1 7.6 0v3"))
   :icons/search               (s24 [:circle {:cx 10.8 :cy 10.8 :r 6.6}] (path "M15.6 15.6 20 20"))
   :icons/settings             (s24 (circle 6.6) (circle 2.4)
                                    (path "M12 5.4V3.4M12 20.6v-2M5.4 12h-2M20.6 12h-2M7.3 7.3 5.9 5.9M18.1 18.1l-1.4-1.4M16.7 7.3l1.4-1.4M5.9 18.1l1.4-1.4"))
   :icons/star-blank           (s24 [:polygon {:points star-points}])
   :icons/star-filled          (fill (s24 [:polygon {:points star-points}]))
   :icons/visibility           (s24 (path "M3.2 12c2.2-4 5.2-6 8.8-6s6.6 2 8.8 6c-2.2 4-5.2 6-8.8 6s-6.6-2-8.8-6Z") (circle 2.7))
   :icons/world                globe})

(def filled-ids #{:icons/triangle-down-filled :icons/star-filled})

(assert (every? icons filled-ids))

(def id->fitted-side
  "How much of the grid of 24 shows for a drawing to be as big as its older one, which filled its
   box. Measured: the wider side of each, as a part of its viewBox"
  {:icons/eraser 16.8 :icons/branches 17 :icons/star-filled 17.1 :icons/calendar 17.1 :icons/add-tag 18.3
   :icons/triangle-down-filled 10.9 :icons/chevron-down 13.4 :icons/task-checkmark 15.4 :icons/settings 17.3
   :icons/expand 22.3 :icons/chevron-left 13.4 :icons/repeat 22.1 :icons/reset 17.1 :icons/note 17.3
   :icons/visibility 18.3 :icons/edit 15.9 :icons/close 12.9 :icons/arrow-down-dashed 17.1 :icons/reload 19.2
   :icons/chevron-right 13.4 :icons/fullscreen 15 :icons/lock 22.2 :icons/add 15.4 :icons/star-blank 17.1
   :icons/chevron-up 13.4 :icons/search 16.4 :icons/arrow-left-dashed 17.1 :icons/world 21.6 :icons/share 17.1
   :icons/add-note 17.3 :icons/sign-out-2 15.7 :icons/arrow-right-dashed 17.1})

(assert (= (set (keys icons)) (set (keys id->fitted-side))))

(defn fit [svg icon-name]
  (let [side (get id->fitted-side icon-name 24)
        from (/ (- 24 side) 2)]
    ;; the line reaches a little over the edge of the box, its ends are not to be cut
    (update svg 1 assoc :viewBox (str from " " from " " side " " side) :overflow "visible")))
