(ns advent-challenge-26.core
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn get-file-input
  [filename]
  (-> filename io/resource slurp))

;; First Advent Challenge - Dic 1st

(defn accumulate-item-id
  [accumulated-items-counter item-id]
  (update accumulated-items-counter
          item-id
          (fn [value] (if value (inc value) 1))))

;; Gotten by checking (sorted-map-by) function documentation, sample is there
(defn compare-non-repeated-keys
  [ids]
  (fn [key1 key2]
    (compare [(get ids key2) key2]
               [(get ids key1) key1])))

(defn first-advent-challenge
  []
  (let [content (get-file-input "advent-of-code-input-1.txt")
        id-list (map Integer/parseInt (str/split content #"\n"))
        counter-ids (reduce accumulate-item-id {} id-list)
        sorted-counters (seq (into (sorted-map-by (compare-non-repeated-keys counter-ids)) counter-ids))
        most-common-ids (map key (take 3 sorted-counters))]
    (reduce * most-common-ids)))

(defn first-advent-challenge-part-2
  []
  (let [content (get-file-input "advent-of-code-input-1.txt")
        id-list (map Integer/parseInt (str/split content #"\n"))
        counter-ids (reduce accumulate-item-id {} id-list)
        sorted-counters (rseq (vec (into (sorted-map-by (compare-non-repeated-keys counter-ids)) counter-ids)))
        least-common-ids (map key (take 3 sorted-counters))]
    (reduce * least-common-ids)))