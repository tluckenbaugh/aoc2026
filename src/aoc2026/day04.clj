(ns aoc2026.day04
  (:require [clojure.string :as str]))

(defn min-instructions [word]
  (->> (iterate inc 1)
       (filter (fn [i]
                 (every? (fn [j]
                           (<= (count (disj (set (take-nth i (drop j word))) \?))
                               1))
                         (range i))))
       (first)))

(defn parse [s] (->> s (str/trim)))
(defn part1 [s]
  (->> s (str/split-lines) (map min-instructions) (reduce +)))
(defn part2 [s] 
  (->> (str/replace s #"[\r\n]" "") (min-instructions)))

(comment
  (def input (parse (slurp "inputs/day04.txt")))
  (part1 input)
  (part2 input))
