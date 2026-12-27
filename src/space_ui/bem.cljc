(ns space-ui.bem
  "Add modifiers to CSS classes as in BEM method.
   See rationale here: http://getbem.com/naming/

   For BEM with elements see: https://github.com/druids/ccn
   Compared to CCN this gist supports maps."
  (:require [clojure.string :as str]))



;; ns private fns ;;

(defn- autoname [v]
  (cond-> v (keyword? v) name))

(defn join-arr [classes]
  (str/join " " (mapv autoname classes)))

(defn join [& classes]
  (str/join " " (mapv autoname classes)))


(defn- unfold-modifier-maps [possible-modifier-map]
  (if-not (map? possible-modifier-map)
    possible-modifier-map
    (mapv first (filterv second possible-modifier-map))))

(defn- flatten-modifiers [modifiers]
  (flatten (mapv unfold-modifier-maps modifiers)))

(defn class-mod [base-class-str modifier-str]
  (let [modifier-name (cond-> modifier-str
                              (str/ends-with? modifier-str "?")
                              (subs 0 (dec (count modifier-str))))]
    (str base-class-str "--" modifier-name)))
(assert (= "band--apart" (class-mod "band" "apart") (class-mod "band" "apart?")))

(defn class-elem [base-class-str elem-str]
  (let [modifier-name (cond-> elem-str
                              (str/ends-with? elem-str "?")
                              (subs 0 (dec (count elem-str))))]
    (str base-class-str "__" modifier-name)))
(assert (= "band__apart" (class-elem "band" "apart") (class-elem "band" "apart?")))


(defn- bem-str-strict-1
  [base-class-name modifiers-map]
  (if (empty? modifiers-map)
    (name base-class-name)
    (let [base-class-name (name base-class-name)
          -append         (fn [final-class-name modifier-name mod-value]
                            (if (and mod-value modifier-name)
                              (str final-class-name " " (class-mod base-class-name (name modifier-name)))
                              final-class-name))]
      (reduce-kv -append base-class-name modifiers-map))))
(assert (= "dang dang--bang" (bem-str-strict-1 :dang {:bang 1, :fang nil})))
(assert (= "dang" (bem-str-strict-1 :dang nil)))


(defn- bem-str-strict
  [css-class-name modifiers]
  (let [base-class-str (name css-class-name)
        modifiers      (flatten-modifiers modifiers)
        -append        (fn [final-class-name modifier-name]
                         (if modifier-name
                           (str final-class-name " " (class-mod base-class-str (name modifier-name)))
                           final-class-name))]
    (reduce -append base-class-str modifiers)))


;; API ;;

(defn bem-str
  "Pass class name and any number of modifiers or vectors/maps of modifiers
   ^String/^Keyword css-class-name
   & modifiers

   Example
   (bem-str :bem :mod1 [:mod2 :mod3] {:mod4 false :mod5 1})
   => \"bem bem--mod1 bem--mod2 bem--mod3 bem--mod5\""
  [css-class-name & [m1 m2 :as modifiers]]
  (if (and (not m2) (map? m1))
    (bem-str-strict-1 css-class-name m1)
    (bem-str-strict css-class-name modifiers)))

(assert (= "bem bem--mod1 bem--mod2 bem--mod3 bem--mod5"
           (bem-str :bem :mod1 [:mod2 :mod3] {:mod4 false :mod5 1})))


(defn bem
  "Returns a hash-map like {:class \"your-computed-class ...\"}
   See bem-str doc for details."
  ([css-class-name]
   {:class (autoname css-class-name)})
  ([css-class-name & [m1 m2 :as modifiers]]
   (if (and (not m2) (map? m1))
     {:class (bem-str-strict-1 css-class-name m1)}
     {:class (bem-str-strict css-class-name modifiers)})))

(assert (= {:class "base base--mod1"} (bem :base {:mod1 1, :mod2 nil})))
(assert (= {:class "base base--fvff"} (bem :base "fvff")))


(defn cx-str
  "render a BEM string with additional classes
   (cx-str :unit {:mods/imp true} [:position]) -> \"unit unit--imp position\""
  ([base mods-map additional-classes]
   (join-arr (into [(bem-str base mods-map)] additional-classes)))
  ([block-name element-name mods-map additional-classes]
   (let [base (str (autoname block-name) "__" (autoname element-name))]
     (join-arr (into [(bem-str base mods-map)] additional-classes))))
  ([{:keys [:bem/base :bem/element :bem/mods :bem/addons]
     :as map:prms}]
   (if element
     (cx-str base element mods addons)
     (cx-str base mods addons))))


(assert (= "unit unit--imp position"
           (cx-str :unit {:mods/imp true} [:position])))

(assert (= "unit unit--imp position"
           (cx-str :unit {:mods/imp true} [:position])))

(assert (= "unit__body unit__body--imp position"
           (cx-str :unit :body {:mods/imp true} [:position])))

(assert (= "unit__body unit__body--imp position"
           (cx-str {:bem/base    :unit
                    :bem/element :body
                    :bem/mods    {:mods/imp true}
                    :bem/addons  [:position]})))

(def cx-str-mem (memoize cx-str))

