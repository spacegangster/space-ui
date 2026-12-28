(ns space-ui.util.ids-test
  (:require [clojure.test :as t]
            [space-ui.util.ids :as ids]))

(t/deftest read-id-test
  (let [uuid (parse-uuid "019b22e2-79b0-7c3a-9f51-6d0c4be8a712")]
    (doseq [text [(str uuid) (str uuid ".") (str uuid "?a=1") (str " " uuid) (.toUpperCase (str uuid))]]
      (t/is (= uuid (ids/read-id text)) text))
    (t/is (nil? (ids/read-id (subs (str uuid) 0 20))) "a part of one is no number either")
    (t/is (nil? (ids/read-id (str uuid "a")))))
  (doseq [[text id] {"0" 0, "500041" 500041, "500041." 500041, "500041)" 500041, "-3" -3}]
    (t/is (= id (ids/read-id text)) text))
  (doseq [text ["" "new" "id-33" "id-default" "33abc" "rec-inst--33--2020-01-01T00-00-00-000Z" nil :core/new]]
    (t/is (nil? (ids/read-id text)) (pr-str text))
    (t/is (= text (ids/read-id-or-text text)))))
