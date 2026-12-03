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

;; First Advent Challenge - Dic 1st

(def fixed-traypoints-pattern
  (str/split "roygbv" #""))

(defn steps-to-command
  [command remaining-pattern]
  (cond
    (= -1 (.indexOf remaining-pattern command)) [(concat remaining-pattern fixed-traypoints-pattern) (.indexOf (concat remaining-pattern fixed-traypoints-pattern) command)]
    (= 0 (.indexOf remaining-pattern command)) [(concat remaining-pattern fixed-traypoints-pattern) (inc (.indexOf (rest (concat remaining-pattern fixed-traypoints-pattern)) command))]
    :else [remaining-pattern (.indexOf remaining-pattern command)]))

(defn calculate-waypoint-path
  [program waypoints-pattern path-sum]
  (if (empty? program)
    path-sum
    (let [next-command (first program)
          [result-pattern steps] (steps-to-command next-command waypoints-pattern)]
      (recur (rest program) (nthrest result-pattern steps) (+ path-sum steps)))))

;; Second Advent Challenge - Dic 2nd

(defn second-advent-challenge
  []
  (let [content (get-file-input "advent-challenge-input-day2.txt")
        program (str/split content #"")]
    (calculate-waypoint-path program fixed-traypoints-pattern 0)))

(defn arrange-program
  [program]
  (let [occurrences (reduce accumulate-item-id {} program)]
    (vec (concat
               (repeat (get occurrences "r" 0) "r")
               (repeat (get occurrences "v" 0) "v")
               (repeat (get occurrences "b" 0) "b")
               (repeat (get occurrences "g" 0) "g")
               (repeat (get occurrences "y" 0) "y")
               (repeat (get occurrences "o" 0) "o")))))

(defn second-advent-challenge-part-2
  []
  (let [content (get-file-input "advent-challenge-input-day2.txt")
        program (arrange-program (str/split content #""))]
    (calculate-waypoint-path program fixed-traypoints-pattern 0)))