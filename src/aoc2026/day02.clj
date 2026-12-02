(ns aoc2026.day02
  (:require [clojure.string :as str]))

(defn parse [s] (str/trim s))

(def distances
  {[\r \r] 6 [\r \o] 1 [\r \y] 2 [\r \g] 3 [\r \b] 4 [\r \v] 5
   [\o \r] 5 [\o \o] 6 [\o \y] 1 [\o \g] 2 [\o \b] 3 [\o \v] 4
   [\y \r] 4 [\y \o] 5 [\y \y] 6 [\y \g] 1 [\y \b] 2 [\y \v] 3
   [\g \r] 3 [\g \o] 4 [\g \y] 5 [\g \g] 6 [\g \b] 1 [\g \v] 2
   [\b \r] 2 [\b \o] 3 [\b \y] 4 [\b \g] 5 [\b \b] 6 [\b \v] 1
   [\v \r] 1 [\v \o] 2 [\v \y] 3 [\v \g] 4 [\v \b] 5 [\v \v] 6})
(defn part1 [s]
  (->> (str "r" s) (partition 2 1) (map distances) (reduce +)))

(def offset {\r 0 \o 5 \y 4 \g 3 \b 2 \v 1})
(defn part2 [s]
  (->> (str "r" s) (sort-by offset) (partition 2 1) (map distances) (reduce +)))

(comment
  (def input (parse (slurp "inputs/day02.txt")))
  (part1 input)
  (part2 input))