(ns space-ui.util.popover-place
  "Where a popup goes that is fixed to the window and belongs to an element")


(def ^:private gap-px 6)
(def ^:private margin-px 8)

(defn place
  "Where a popover of size w×h goes for an anchor rect in a vw×vh window:
   below the anchor when it fits, else above when that fits, else on the
   roomier side; from the anchor's left edge (its right one with :end),
   kept inside the window, over the anchor when neither side holds it. Returns fixed :top/:left in px."
  [{:keys [top bottom left right]} w h vw vh align]
  (let [below  (- vh bottom gap-px margin-px)
        above  (- top gap-px margin-px)
        down?  (or (<= h below) (and (> h above) (>= below above)))
        x      (if (= align :end) (- right w) left)]
    {:top  (max margin-px (min (if down? (+ bottom gap-px) (- top gap-px h)) (- vh h margin-px)))
     :left (max margin-px (min x (- vw w margin-px)))}))

(assert (= {:top 126 :left 100} (place {:top 100 :bottom 120 :left 100 :right 140} 200 300 1000 800 :start))
        "fits below: below the anchor, from its left edge")
(assert (= {:top 394 :left 100} (place {:top 700 :bottom 720 :left 100 :right 140} 200 300 1000 800 :start))
        "no room below: above the anchor")
(assert (= {:top 126 :left 792} (place {:top 100 :bottom 120 :left 900 :right 940} 200 50 1000 800 :start))
        "kept inside the window on the right")
(assert (= {:top 126 :left 740} (place {:top 100 :bottom 120 :left 900 :right 940} 200 50 1000 800 :end))
        ":end aligns the right edges")
(assert (= {:top 192 :left 100} (place {:top 300 :bottom 320 :left 100 :right 140} 200 600 1000 800 :start))
        "fits neither side: up from the window's bottom edge, all of it in view")


(defn keep-above
  "at, for a popover of height h, unless it opened above the anchor and still
   fits there: then it stays above, so a list that shrinks as one types does
   not jump to the other side."
  [at above? anchor-top h]
  (let [top (- anchor-top h gap-px)]
    (if (and above? (>= top 8)) (assoc at :top top) at)))

(assert (= {:top 594 :left 1} (keep-above {:top 726 :left 1} true 700 100)))
(assert (= {:top 726 :left 1} (keep-above {:top 726 :left 1} false 700 100)))
(assert (= {:top 126 :left 1} (keep-above {:top 126 :left 1} true 100 200)) "no room above")


(defn measure-place
  "Where popup `el` goes now for `anchor`, both DOM elements: `place`, with :down?,
   whether it is below the anchor. :align as in `place`; :within, an element around the
   anchor whose left and right edges count instead of the anchor's; :was-down? is the :down? of
   the last time, nil at first."
  [^js anchor ^js el {:keys [align within was-down?]}]
  (let [r  (.getBoundingClientRect anchor)
        x  (.getBoundingClientRect (or within anchor))
        h  (.-offsetHeight el)
        at (place {:top (.-top r) :bottom (.-bottom r) :left (.-left x) :right (.-right x)}
                  (.-offsetWidth el) h
                  (.-innerWidth js/window) (.-innerHeight js/window)
                  align)
        at (keep-above at (false? was-down?) (.-top r) h)]
    (assoc at :down? (>= (:top at) (.-bottom r)))))
