(ns space-ui.util.smooth-scroll
  "Eased scrolling to an anchor, the standard for in-page jumps (styling.mdc R4.4).

   CSS `scroll-behavior: smooth` has no easing or duration, so this animates
   scrollTop itself: ease-in-out cubic, a duration that grows with the square
   root of the distance (240–640ms), the nearest scrolling ancestor rather than
   the window (lab pages scroll inside their shell), the target's own
   `scroll-margin-top` as the offset under sticky chrome. A wheel, touch or key
   from the user cancels it; prefers-reduced-motion jumps at once.

   On an `<a href=\"#id\">`: `{:href \"#id\" :data-app-link \"false\" :on-click
   on-anchor-click}`. data-app-link keeps an app's own router from taking it.")


(defn ease-in-out-cubic
  "t in [0 1] → progress in [0 1]; starts gently and lands softly."
  [t]
  (if (< t 0.5)
    (* 4 t t t)
    (let [u (- (* 2 t) 2)]
      (+ 1 (/ (* u u u) 2)))))

(assert (= 0 (ease-in-out-cubic 0)))
(assert (= 1 (ease-in-out-cubic 1)))
(assert (= 0.5 (ease-in-out-cubic 0.5)))
(assert (< (ease-in-out-cubic 0.1) 0.1) "slow start")

(defn duration-ms
  "How long a jump of `distance` px takes: longer jumps take longer, within bounds."
  [distance]
  (-> (* 14 (js/Math.sqrt (js/Math.abs distance)))
      (max 240)
      (min 640)))

(assert (= 240 (duration-ms 0)))
(assert (= 640 (duration-ms 1e6)))
(assert (< 240 (duration-ms 900) 640))


(defn- scroller? [^js el]
  (let [oy (.-overflowY (js/getComputedStyle el))]
    (and (contains? #{"auto" "scroll" "overlay"} oy)
         (> (.-scrollHeight el) (.-clientHeight el)))))

(defn scroll-parent
  "The nearest ancestor of `el` that scrolls, else the document's scroller."
  ^js [^js el]
  (loop [p (.-parentElement el)]
    (cond
      (nil? p)      (.-scrollingElement js/document)
      (scroller? p) p
      :else         (recur (.-parentElement p)))))

(defn- reduced-motion? []
  (.-matches (js/matchMedia "(prefers-reduced-motion: reduce)")))

(defonce ^:private !cancel (atom nil))

(def ^:private interrupt-events ["wheel" "touchstart" "keydown" "mousedown"])

(defn scroll-to-el!
  "Scroll `el` to the top of its scroller, under its scroll-margin-top, eased.
   A newer call or the user's own scrolling stops the one running."
  [^js el]
  (when-let [f @!cancel] (f))
  (let [sc     (scroll-parent el)
        margin (js/parseFloat (.-scrollMarginTop (js/getComputedStyle el)))
        from   (.-scrollTop sc)
        top    (- (+ from (.-top (.getBoundingClientRect el)))
                  (if (= sc (.-scrollingElement js/document))
                    0
                    (.-top (.getBoundingClientRect sc)))
                  (if (js/isNaN margin) 0 margin))
        to     (-> top (max 0) (min (- (.-scrollHeight sc) (.-clientHeight sc))))
        dist   (- to from)
        dur    (duration-ms dist)
        t0     (js/performance.now)
        raf    (atom nil)
        stop!  (fn stop! []
                 (some-> @raf js/cancelAnimationFrame)
                 (doseq [e interrupt-events] (.removeEventListener sc e stop! #js {:passive true}))
                 (reset! !cancel nil))]
    (if (or (reduced-motion?) (< (js/Math.abs dist) 2))
      (set! (.-scrollTop sc) to)
      (do
        (doseq [e interrupt-events] (.addEventListener sc e stop! #js {:passive true}))
        (reset! !cancel stop!)
        (letfn [(tick [now]
                  (let [t (min 1 (/ (- now t0) dur))]
                    (set! (.-scrollTop sc) (+ from (* dist (ease-in-out-cubic t))))
                    (if (< t 1)
                      (reset! raf (js/requestAnimationFrame tick))
                      (stop!))))]
          (reset! raf (js/requestAnimationFrame tick)))))))

(defn scroll-to-id!
  "Scroll to the element with `id`, put its #id in the address without a
   history entry, and move focus to it for keyboards and screen readers."
  [id]
  (when-let [el (.getElementById js/document id)]
    (scroll-to-el! el)
    (.replaceState js/history nil "" (str "#" id))
    (when-not (.hasAttribute el "tabindex") (.setAttribute el "tabindex" "-1"))
    (.focus el #js {:preventScroll true})))

(defn on-anchor-click
  "on-click for `<a href=\"#id\">`: an eased scroll instead of the browser's jump.
   A modified click (new tab, etc.) is left to the browser."
  [^js e]
  (let [href (.. e -currentTarget (getAttribute "href"))]
    (when (and (string? href) (= "#" (subs href 0 1))
               (not (or (.-metaKey e) (.-ctrlKey e) (.-shiftKey e) (.-altKey e))))
      (.preventDefault e)
      (scroll-to-id! (subs href 1)))))
