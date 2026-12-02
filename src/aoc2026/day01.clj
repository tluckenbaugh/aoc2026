(ns aoc2026.day01
  (:require [clojure.string :as str]))

(defn parse [s] (->> (str/split-lines s) (map parse-long)))
(defn part1 [xs]
  (->> xs frequencies (sort-by val >) (take 3) (map key) (reduce *)))
(defn part2 [xs]
  (->> xs frequencies (sort-by val) (take 3) (map key) (reduce *)))

(comment
  (def input (parse (slurp "inputs/day01.txt")))
  (part1 input)
  (part2 input))