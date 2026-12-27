(ns space-ui.util.ids
  "Ids of things as text: in an address, in the page, inside another id.
   Everything that reads one goes through here. js/parseInt reads the uuid 019b… as 19."
  (:require [clojure.string :as str]))

(def ^:private regex:uuid #"^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}(?![0-9a-z-])")

(def ^:private regex:number #"^-?[0-9]+(?![0-9a-z-])")

(defn read-uuid
  "nil when the text doesn't begin with a uuid"
  [s]
  (when (string? s)
    (some-> (re-find regex:uuid (str/lower-case (str/trim s))) (parse-uuid))))

(defn read-id
  "A uuid or a number, nil for anything else, also for a part of a uuid.
   There may be something after it: a link copied from a chat often has the full stop too"
  [s]
  (or (read-uuid s)
      (when (string? s)
        (some-> (re-find regex:number (str/lower-case (str/trim s))) (parse-long)))))

(defn read-id-or-text
  "For ids that can also be a text: of an occurrence, a name"
  [s]
  (or (read-id s) s))

(assert (= [500041 500041 -5 nil nil nil] (map read-id ["500041" "500041." "-5" "019b22e2-79b0" "id-33" nil])))
