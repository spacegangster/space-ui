(ns space-ui.comp-attrs
  "Helpers for :data-component-fn on Reagent component roots (dev tooling, tests).

   Dev (`goog.DEBUG`): readable `\"namespace/fn-name\"`.
   Release: short opaque base36 hash of that string (same call sites, no DOM leaks).")


(defn- readable-id
  "Namespaced symbol → \"ns/name\". Throws if the symbol has no namespace."
  [component-sym]
  (let [ns (namespace component-sym)]
    (when (nil? ns)
      (throw (ex-info "data-component-fn requires a namespaced symbol"
                      {:symbol component-sym})))
    (str ns "/" (name component-sym))))


#?(:cljs
   (defn- mangle-id
     "Stable short opaque id for release builds."
     [readable]
     (.toString (hash readable) 36)))


(defn id
  "Resolve a namespaced symbol to a data-component-fn string.
   Dev:  (id 'facade.views.root/root) => \"facade.views.root/root\"
   Rel:  short base36 hash of that string."
  [component-sym]
  (let [readable (readable-id component-sym)]
    #?(:cljs (if ^boolean goog.DEBUG
               readable
               (mangle-id readable))
       :clj readable)))


(defn- resolve-component-id [component-id]
  (cond
    (symbol? component-id)
    (id component-id)

    (string? component-id)
    #?(:cljs (if ^boolean goog.DEBUG
               component-id
               (mangle-id component-id))
       :clj component-id)

    :else
    (throw (ex-info "data-component-fn id must be a namespaced symbol or string"
                    {:component-id component-id}))))


(defn data
  "Merge :data-component-fn into a hiccup attrs map.
   Pass a namespaced symbol for refactor-safe ids, e.g. 'my.ns/face."
  [component-id attrs]
  (assoc (or attrs {}) :data-component-fn (resolve-component-id component-id)))


(assert
  (= "facade.views.root/root"
     (readable-id 'facade.views.root/root)))
