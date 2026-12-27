(ns space-ui.util.dom
  (:require [clojure.string :as s]
            [cljs.reader :as reader]
            [space-ui.util.ids :as ids]
            [space-ui.const.keycodes :as kc]
            ["./set-caret-position" :refer [setCaretPosition]])
  (:import [goog.object]))

(def ^js window ^js js/window)
(def ^js doc ^js js/document)
(def ^js doc-el ^js js/document.documentElement)
(def day-millis (* 86400 1000))

(defn- gid [id]
  (.getElementById js/document id))

(defn get-body-width []
  (.-width (.getBoundingClientRect (.-body js/document))))

(def ^IFn jsget
  "(jsget obj key1 & keypath)"
  js/goog.object.getValueByKeys)


(defn get-elem-pos [elem]
  (let [rect (.getBoundingClientRect elem)]
    {:width  (.-width rect)
     :height (.-height rect)
     :top    (.-top rect)
     :left   (.-left rect)}))

(defn elem-height [elem]
  (:height (get-elem-pos elem)))

(defn get-window-scroll []
  (or (.-pageYOffset window)
      (-> doc .-documentElement .-scrollTop)
      (-> doc .-body .-scrollTop)
      0))

(defn scroll-to! [scroll]
  (let [res-scroll-y (- scroll (get-window-scroll))]
    (.scrollBy window 0 res-scroll-y)))

(defn scroll-by! [scroll]
  (.scrollBy window 0 scroll))

(defn set-style! [^js/Element elem, style-map]
  (let [style-obj (^js .-style elem)
        set-style-attr! (fn [style-obj k v]
                          (aset style-obj k v)
                          style-obj)]
    (reduce-kv set-style-attr! style-obj style-map)))
(comment
  (set-style! js/window.temp2 {"height" 0, "overflow" "hidden"}))


(defn get-viewport-height []
  js/window.innerHeight)

(defn- string-key-memoize
  "primitive memoize to cache string manipulating functions"
  [f]
  ;; not a plain object: a text such as hasOwnProperty or __proto__ would be one of its own names
  (let [-cache (js/Map.)]
    (fn [in-str]
      (if (.has -cache in-str)
        (.get -cache in-str)
        (let [v (f in-str)]
          (.set -cache in-str v)
          v)))))



;; HTML decoders

(def ^{:private true} -dom-parser (js/DOMParser.))

(def html-decode->text
  "Uses an xss-safe DOM parser (doesn't allow inline scripts)"
  (string-key-memoize
    (fn html-decode-fn [escaped-html]
      ;; https://stackoverflow.com/questions/1912501/unescape-html-entities-in-javascript
      (if (nil? escaped-html)
        ""
        (do (assert (string? escaped-html) "escaped-html must be string or nil")
            (let [doc ^js (.parseFromString -dom-parser escaped-html "text/html")]
              (aget doc "documentElement" "textContent")))))))

(assert (= "a guidehttps://example.com/walks/"
           (html-decode->text "<p>a guide</p><p><a href=\"https://example.com/walks/\" target=\"_blank\">https:&#x2F;&#x2F;example.com&#x2F;walks&#x2F;</a></p>")))
(assert (= "www" (html-decode->text "www")))
(assert (= "" (html-decode->text nil)))
(assert (= ["hasOwnProperty" "b" "b"] (mapv html-decode->text ["hasOwnProperty" "b" "b"])))


(def html-decode->html
  "Uses an xss-safe DOM parser (doesn't allow inline scripts)"
  (string-key-memoize
    (fn html-decode-fn [escaped-html]
      ;; https://stackoverflow.com/questions/1912501/unescape-html-entities-in-javascript
      (if (nil? escaped-html)
        ""
        (do (assert (string? escaped-html) "escaped-html must be string or nil")
            (let [doc ^js (.parseFromString -dom-parser escaped-html "text/html")]
              (aget doc "body" "innerHTML")))))))

(assert
  (= "<p>a guide</p><p><a href=\"https://example.com/walks/\" target=\"_blank\">https://example.com/walks/</a></p>"
     (html-decode->html "<p>a guide</p><p><a href=\"https://example.com/walks/\" target=\"_blank\">https:&#x2F;&#x2F;example.com&#x2F;walks&#x2F;</a></p>")))
(assert (= "www" (html-decode->html "www")))
(assert (= "" (html-decode->html nil)))


(defn calc-evt-path-js
  "Returns event bubble path array.
  [input ... window]
  The innermost element comes first, window comes last.
  For FF, Chrome, Safari path is from target element to window"
  ^js/Array [evt]
  (or (.-path evt)
      (and (.-composedPath evt)
           (.composedPath evt))
      (if-let [native-event (.-nativeEvent evt)]
        (calc-evt-path-js native-event))))

(defn has-class? [^js/Element elem, class-name]
  (some-> elem (.-classList) (.contains class-name)))

(defn find-in-path
  "evt may be react evt or native evt"
  [^js path-js, ^string class-name]
  (.find path-js #(has-class? % class-name)))

(defn find-in-evt-path
  "evt may be react evt or native evt"
  [^js evt, class-name]
  (find-in-path (calc-evt-path-js evt) class-name))

(defn closest-parent [^js/Element elem, css-class]
  (if-not elem
    nil
    (if (has-class? elem css-class)
      elem
      (recur (.-parentElement elem) css-class))))


(defn add-class [^js/Element el, ^js/String css-class]
  (some-> el (.-classList) (.add css-class))
  el)

(defn auto-add-class
  ([^js/Element el, ^js/String css-class]
   (let [el-has-class? (has-class? el css-class)]
     (when-not el-has-class?
       (add-class el css-class))
     el))
  ([^js/Element el, ^js/String css-class & classes]
   (auto-add-class el css-class)
   (doseq [c classes
           :when c]
     (auto-add-class el c))
   el))



(defn evt-has-in-path? [^js evt, ^js/String class-name]
  (boolean (find-in-evt-path evt class-name)))


(defn get-element-by-id [id]
  (js/document.getElementById id))

(defn ^js/Number parse-int-or-nil [v]
  (let [x (js/parseInt v)]
    (if (js/isNaN x) nil x)))

(defn elem->eid-raw [^js/Element elem]
  (jsget elem "dataset" "entityId"))

(defn parse-elem-eid [^js/Element elem]
  (let [eid-raw (elem->eid-raw elem)]
    (ids/read-id-or-text eid-raw)))

(defn- -reduce-find-data-entity-id [_ el]
  (if (elem->eid-raw el)
    (reduced el)))

(defn react-evt->evt-basics
  "oh the most advanced helper that will find an element with data-entity-id in path
  and take entity-id and idx from its dataset"
  [react-evt]
  (let [path   (-> (calc-evt-path-js react-evt) js->clj)
        target (reduce -reduce-find-data-entity-id nil path)]
    {:evt/eid (parse-elem-eid target)
     :evt/idx (some-> (jsget target "dataset" "idx") parse-int-or-nil)}))

(defn evt->entity-id [^js evt]
  (parse-elem-eid (.-currentTarget evt)))

(defn evt->data-prop [^js react-evt prop]
  (some-> react-evt (jsget "currentTarget" "dataset" prop)))

(defn evt->data-idx [^js react-evt]
  (evt->data-prop react-evt "idx"))


(defn ^js/Element get-first-by-classname
  ([^js/String classname]
   (aget (js/document.getElementsByClassName classname) 0))
  ([^js/String classname, ^js/Element element]
   (aget (.getElementsByClassName element classname) 0)))


(defn select-one [sel & [ctx]]
  (.querySelector (or ctx js/document) sel))

(defn select-all [sel & [ctx]]
  (.querySelectorAll (or ctx js/document) sel))

(defn value-or-content [^js/Element el]
  (if (#{"INPUT" "TEXTAREA"} (.-tagName el))
    (.-value el)
    (.-textContent el)))

(defn get-target-text [evt]
  (.. evt -currentTarget -textContent))

(defn get-target-value [evt]
  (.. evt -currentTarget -value))

(defn- -data-attrs-mapper [[k v]]
  (vector (str "data-" (name k)) v))

(defn render-data-attrs [hmap]
  (into {} (map -data-attrs-mapper hmap)))

(defn- camel-dash-replace [match]
  (str "-" (.toLowerCase (first match))))

(defn is-element? [x]
  (instance? js/HTMLElement x))

(defn camel->dashes
  "Convert camelCase identifier string to hyphen-separated keyword."
  [id]
  (s/replace id #"[A-Z]" camel-dash-replace))

(defn dataset->clj-raw [ds]
  (let [keys (js->clj (.keys js/Object ds))]
    (persistent!
      (reduce (fn [mem key]
                (assoc! mem (keyword (camel->dashes key)) (aget ds key)))
              (transient {})
              keys))))

(defn try-parse-int [str]
  (let [parse-res (js/parseInt str)]
    (if (js/isNaN parse-res)
      str
      parse-res)))

(defn read-number-or-nil [str]
  (try
    (let [read-res (reader/read-string str)]
      (if (number? read-res)
        read-res
        nil))
    (catch js/Error e
      nil)))

(defn read-keyword-or-nil [str]
  (try
    (let [read-res (reader/read-string str)]
      (if (keyword? read-res)
        read-res
        str))
    (catch js/Error e
      str)))

(defn autoparse [str]
  (cond
    (#{"null" "nil"} str) nil
    (empty? str) nil
    :else
    (or
      (read-number-or-nil str)
      (read-keyword-or-nil str)
      str)))
;(autoparse "aaa:2323")



(defn set-caret-to-start! [^js/Element el]
  (setCaretPosition el 0))

(defn set-caret-to-end! [^js/Element el]
  (let [content (value-or-content el)
        cl (.-length content)]
    (setCaretPosition el cl)))

(comment
  (value-or-content js/window.t1)
  (set-caret-to-start! js/window.t1)
  (set-caret-to-end! js/window.t1))


(defn focus-element [^js/Element el, & [^keyword caret-pos]]
  ;(js/console.log (pr-str ::act-el) js/document.activeElement)
  (if-not el
    (js/console.warn "space-ui/focus-element: no element is passed"))
  ; will help you diagnose your focus errors faster
  (if (and (not= el doc-el) (not (.contains doc-el el)))
    (js/console.error "space-ui/focus-element: passed element isn't in the DOM", el))
  (when el
    (try
      (.click el)
      (catch js/Error e nil))
    (.focus el) ; iOS, and possibly android don't have click, but focus works
    (case caret-pos
      :caret/first (set-caret-to-start! el)
      :caret/last (set-caret-to-end! el)
      nil)))

(comment
  (focus-element js/window.t1))


(defn focus-selector [sel & [^keyword caret-pos]]
  (when-let [el (select-one sel)]
    (focus-element el caret-pos)))

(defn focus-id [id & [^keyword caret-pos]]
  (when-let [el (gid id)]
    (focus-element el caret-pos)))


(defn focus-selector--delayed
  ([sel]
   (focus-selector--delayed sel 50))
  ([sel timeout]
   (js/setTimeout #(focus-selector sel) timeout)))


(defn evt->keycode-kw [react-evt]
  (some->> react-evt (^js .-keyCode) kc/kc->kw))

(defn dispatch-on-keycode [dipatch-map evt]
  (when-let [f (get dipatch-map (evt->keycode-kw evt))]
    (^js .preventDefault evt)
    (f evt)))

