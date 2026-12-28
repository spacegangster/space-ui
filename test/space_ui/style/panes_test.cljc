(ns space-ui.style.panes-test
  "The text on a pane reads, whatever gradient the pane lies on"
  (:require [clojure.test :as t]
            [space-ui.style.panes :as panes]))

(t/deftest contrast-test
  (let [black {:h 0 :s 0 :l 0}
        white {:h 0 :s 0 :l 100}]
    (t/is (< 20.9 (panes/calc-contrast black white) 21.1))
    (t/is (= (panes/calc-contrast black white) (panes/calc-contrast white black)))
    (t/is (= 1.0 (double (panes/calc-contrast white white))))
    (t/is (< 4.4 (panes/calc-contrast {:h 0 :s 0 :l 46.7} white) 4.6) "#777, the textbook near miss")))

(t/deftest text-reads-test
  (doseq [[pane-style colors]
          {:pane-style/light-on-dark [{:h 205 :s 38 :l 24} {:h 196 :s 24 :l 40} {:h 38 :s 22 :l 56}]
           :pane-style/dark-on-light [{:h 200 :s 52 :l 88} {:h 48 :s 60 :l 92} {:h 20 :s 62 :l 86}]}]
    (t/testing pane-style
      (let [alpha (panes/calc-alpha pane-style colors)]
        (t/is (< 0 alpha 1) "still glass")
        (t/is (<= 4.5 (panes/calc-text-contrast pane-style alpha colors)))
        (t/is (<= 4.5 (panes/calc-text-contrast--lit pane-style alpha colors)) "with a light over it too")))))
