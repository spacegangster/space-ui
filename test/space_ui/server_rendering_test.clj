(ns space-ui.server-rendering-test
  "What space_ui/readme.md promises a server: these are drawn by Hiccup 1, called as functions"
  (:require [clojure.string :as str]
            [clojure.test :as t]
            [hiccup.core :as hiccup]
            [space-ui.burger :as burger]
            [space-ui.button :as btn]
            [space-ui.icons :as icons]
            [space-ui.inputs.checkbox :as checkbox]
            [space-ui.link :as link]
            [space-ui.progress-bar :as progress-bar]))


(defn- draw [hiccup]
  (hiccup/html hiccup))

(defn- has? [html part]
  (str/includes? html part))


(t/deftest every-face-is-drawn-test
  (doseq [[about hiccup]
          {"plain"         (btn/plain {:btn/label "Save"})
           "plain, icon"   (btn/plain {:btn/label "Add" :btn/icon :icons/add})
           "cta"           (btn/cta-blue {:btn/label "Go"})
           "textual"       (btn/textual {:btn/label "Cancel"})
           "icon"          (btn/icon :icons/close {:btn/title "Close"})
           "icon-link"     (btn/icon-link {:btn/icon :icons/external :btn/href "/"})
           "link"          (btn/link {:btn/label "Read" :btn/href "/"})
           "inline link"   (link/inline {:comp/label "Read" :comp/href "/"})
           "box link"      (link/box {:comp/label "Read" :comp/href "/" :comp/icon :icons/external})
           "burger"        (burger/face {:comp/title "Menu"})
           "tick"          (checkbox/face {:comp/label "Done" :comp/checked? true})
           "fill"          (checkbox/face {:comp/label "Done" :comp/mark :mark/fill})
           "progress"      (progress-bar/face {:comp/share 40 :comp/label "Done"})}]
    (t/testing about
      (let [html (draw hiccup)]
        (t/is (str/starts-with? html "<"))
        (t/is (not (re-find #"class=\"[^\"]*(?:^|[\" ]):" html)) "no keyword printed as a class")
        (t/is (not (has? html "style=\"{")) "no map printed as a style")))))


(t/deftest state-is-told-test
  (t/testing "a checkbox says both of its states"
    (t/is (has? (draw (checkbox/face {:comp/label "Done" :comp/checked? true})) "aria-pressed=\"true\""))
    (t/is (has? (draw (checkbox/face {:comp/label "Done"})) "aria-pressed=\"false\"")))
  (t/testing "an open burger has the class its cross is drawn by"
    (t/is (has? (draw (burger/face {:comp/open? true})) "ui-v4-burger ui-v4-burger--open"))))


(t/deftest sizes-are-css-test
  (t/is (has? (draw (icons/icon :icons/add {:icon/size 16})) "width: 16px; height: 16px"))
  (t/testing "two thirds is a ratio on the JVM, and no ratio is CSS"
    (let [html (draw (progress-bar/face {:comp/share (* 100 (/ 2 3))}))]
      (t/is (has? html "width: 66.6"))
      (t/is (not (has? html "/3%"))))))

(t/deftest icon-line-test
  (t/testing "the two lines are the same drawing, only thicker"
    (let [fine (draw (icons/icon :icons/search {:icon/line :line/fine}))
          bold (draw (icons/icon :icons/search {:icon/line :line/bold}))]
      (t/is (has? fine "stroke-width=\"1.3\""))
      (t/is (has? bold "stroke-width=\"1.7\""))
      (t/is (= bold (str/replace fine "1.3" "1.7")))))
  (t/testing "without a line the older drawing and its styles stay"
    (t/is (has? (draw (icons/icon :icons/search)) "svg-icon--search"))
    (t/is (not (has? (draw (icons/icon :icons/search {:icon/line :line/fine})) "svg-icon--search"))))
  (t/testing "an icon given as hiccup under its name, as Lightpad does it, is drawn anew too"
    (t/is (= (draw (icons/icon :icons/note {:icon/line :line/bold}))
             (draw (icons/icon (:icons/note icons/icons) {:icon/name :icons/note :icon/outline? false :icon/line :line/bold})))))
  (t/testing "a filled one keeps its paint, a line one gets none"
    (t/is (has? (draw (icons/icon :icons/star-filled {:icon/line :line/bold})) "fill=\"currentColor\""))
    (t/is (not (has? (draw (icons/icon :icons/star-blank {:icon/line :line/bold})) "fill=\"currentColor\""))))
  (t/testing "another grid gets as much of its own"
    (t/is (has? (draw (icons/icon :icons/timeline {:icon/line :line/bold})) "stroke-width=\"36.97")))
  (t/testing "a button passes it on"
    (t/is (has? (draw (btn/icon :icons/close {:icon/line :line/fine})) "stroke-width=\"1.3\""))))

(t/deftest icon-look-test
  (icons/set-look! #:icon{:line :line/fine :fitted? true})
  (try
    (t/testing "the look goes under what the icon says itself"
      (t/is (has? (draw (icons/icon :icons/close)) "stroke-width=\"1.3\""))
      (t/is (has? (draw (icons/icon :icons/close {:icon/line :line/bold})) "stroke-width=\"1.7\""))
      (t/is (has? (draw (btn/icon :icons/close {})) "stroke-width=\"1.3\"") "a button passes no line on"))
    (t/testing "a fitted one shows less of the grid and keeps the styles by its name"
      (let [html (draw (icons/icon2 {:icon/name :icons/close}))]
        (t/is (has? html "viewBox=\"5.55 5.55 12.9 12.9\""))
        (t/is (has? html "svg-icon--close"))
        (t/is (has? html "svg-icon--fitted"))))
    (t/testing "one without a new drawing is as it was, also when a line is asked for"
      (let [with-look (draw (icons/icon :icons/timeline {:icon/line :line/bold}))]
        (icons/set-look! nil)
        (t/is (= with-look (draw (icons/icon :icons/timeline))))))
    (finally (icons/set-look! nil))))
