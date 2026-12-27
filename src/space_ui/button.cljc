(ns space-ui.button
  "Buttons: plain, the blue one, a bare word, an icon, and a link that looks like a button.
   :comp/pane-style says what kind of pane it stands on.
   A server draws them as well, without handlers: call them, (btn/plain {…}). The functions
   call each other, since hiccup on a server takes no component in a vector."
  (:require [space-ui.bem :as vu]
            [space-ui.icons :as icons]
            [space-ui.style.core-styles :as cs]
            [space-ui.style.color-core :as cc]
            [space-ui.primitives :as prim]))


;;; Style rules are provided by cs/style-rules-ui-v4 (registered globally).
;;; Expose a style-rules var for namespaces that include this component's rules
;;; into a local style block (e.g. dev-cards).

(def style-rules
  (list
    [:.ui-v4-button
     (seq cs/mixin:v4-button)
     [:&--cta
      {:background cs/cta-grad-lod--default}
      ["&:hover"
       {:background cs/cta-grad-lod--hover}]
      ["&:active"
       {:background cs/cta-grad-lod--active}]]]
    [:.ui-v4-button--cta.ui-v4-button--dol
     {:background cs/cta-grad-dol--default}
     ["&:active"
      {:background cs/cta-grad-dol--active}]]))


(defn- pane->dol?
  "Same mapping as cs/calc-input-mods: LOD/light-on-dark panes use --dol (dark text on light fill)."
  [pane-style]
  (contains? (set (cs/calc-input-mods pane-style)) :mods/dol))


(defn- resolve-pane-icon-mods
  [pane-style icon-mods]
  (or icon-mods
      (when pane-style
        [(cs/calc-pane-icon-appearance pane-style)])))


(defn plain
  "Primary v4 button.  Its keys are :btn/…, and:
    :comp/pane-style  — when DOL, adds ui-v4-button--dol modifier"
  [{:btn/keys
    [css-class inherit-color? icon
     on-click on-click-w-evt contain-click? attrs
     mods title label type]
    :comp/keys [pane-style]
    :as params}]
  (let [dol? (pane->dol? pane-style)]
    [:button
     (cond->
       {:class
        (str (some-> css-class name) " "
             (vu/bem-str :ui-v4-button mods
                         {:mods/dol dol?
                          :mods/inherit-color inherit-color?}))
        #?@(:cljs
            [:on-click
             (fn [evt]
               (when (and contain-click? evt)
                 (.stopPropagation evt))
               (when on-click (on-click))
               (when on-click-w-evt (on-click-w-evt evt)))])
        :title (or title (if (string? label) label))
        :type  (or type :button)}
       attrs (merge attrs))
     (when icon
       [:div.ui-v4-button__icon
        (if (keyword? icon)
          (icons/icon icon {:icon/mods (resolve-pane-icon-mods pane-style nil)})
          icon)])
     [:span.ui-v4-button__text label]]))


(defn cta-blue
  "CTA (call-to-action) v4 button with blue gradient."
  [{:as opts}]
  (plain (update opts :btn/mods (comp vec #(conj % :mods/cta)))))


(defn textual
  "Borderless text-only button."
  [{:as params}]
  (plain (update params :btn/mods (comp vec #(conj % :mods/textual)))))


(defn icon-link
  "Icon wrapped in <a> tag."
  [{:btn/keys
    [css-class title href icon-mods icon
     managed-colors? danger? active? round?]
    :keys [:icon/size]
    :as opts}]
  [:a
   {:title (or title (name icon))
    :class (str css-class " "
                (vu/bem-str :ui-v4-button :icon
                            (when round? :round)
                            (when danger? :danger)
                            (when active? :active)))
    :href href}
   (icons/icon icon
    {:icon/active?        active?
     :icon/title          title
     :icon/size           size
     :icon/mods           icon-mods
     :icon/danger?        danger?
     :icon/managed-colors managed-colors?})])


(defn icon
  "Icon-only <button>.

   `:comp/pane-style` — same as [[plain]]: follows `cs/calc-input-mods`
   (`--dol` on light-on-dark / light-on-light). Root `.svg-icon` rules default
   to LOD stroke/fill unless this modifier or a DOL pane scopes them."
  [icon-kw
   & [{:keys [:icon/size :comp/pane-style]
       :btn/keys
       [css-class title on-click icon-mods
        managed-colors? danger? active? round? inherit-color?]
       :as opts}]]
  (let [dol?       (pane->dol? pane-style)
        icon-mods* (resolve-pane-icon-mods pane-style icon-mods)]
    [:button
     {:title    (or title (name icon-kw))
      :class    (str (some-> css-class name) " "
                     (vu/bem-str :ui-v4-button :icon
                                 (when round? :round)
                                 (when danger? :danger)
                                 (when active? :active)
                                 {:mods/dol           dol?
                                  :mods/inherit-color inherit-color?}))
      :on-click on-click}
     (icons/icon icon-kw
      {:icon/active?        active?
       :icon/mods           icon-mods*
       :icon/size           size
       :icon/danger?        danger?
       :icon/managed-colors managed-colors?})]))


(defn link
  "Button-styled <a> element.  Drop-in for [[plain]] when an anchor is needed.
   :comp/href          — URL to navigate to.
   :comp/target-blank? — open in a new tab (adds target=_blank rel=noopener).
   :comp/pane-style    — DOL panes add ui-v4-button--dol."
  [{:btn/keys [css-class mods label title attrs]
    :comp/keys [pane-style href target-blank?]}]
  (let [dol? (pane->dol? pane-style)]
    [:a
     (cond-> {:class  (str (some-> css-class name) " "
                           (vu/bem-str :ui-v4-button mods {:mods/dol dol?}))
              :href   href
              :title  (or title (if (string? label) label))}
       attrs (merge attrs)
       target-blank? (assoc :target "_blank" :rel "noopener noreferrer"))
     [:span.ui-v4-button__text label]]))
