(ns aoc2026.day03
  (:require [clojure.string :as str])
  (:require [clojure.set :as set]))

(defn parse-grid-by-char [ch s]
  (into (hash-set)
        (for [[r line] (map-indexed vector (str/split-lines s))
              [c x]    (map-indexed vector line)
              :when    (= x ch)]
          [r c])))

(defn parse [s] (->> s str/trim (parse-grid-by-char \#)))

(defn part1 [trees]
  (let [rows (group-by first trees)]
    (count
     (for [[r ps]   rows
           :let     [cs (vec (sort (map second ps)))]
           i        (range (count cs))
           c2       (subvec cs (inc i))
           :let     [c1 (cs i)
                     d  (- c2 c1)]
           :when    (and (trees [(+ r d) c1])
                         (trees [(+ r d) c2]))]
       1))))

(defn part2 [trees]
  (let [ts (vec trees)]
    (quot
     (count
      (for [[pr pc :as p] ts
            [qr qc :as q] ts
            :when (not= p q)
            :let  [dr (- qr pr)
                   dc (- qc pc)]
            :when (and (trees [(- pr dc) (+ pc dr)])
                       (trees [(- qr dc) (+ qc dr)]))]
        1))
     4)))

(comment
  (def input (parse (slurp "inputs/day03.txt")))
  (part1 input)
  (part2 input))

input

(->>  "#####
#####
#####
#####
#####
"
      (parse)
      (part1))

(set/intersection #{1 2 3} #{2 3 4} #{3 4 5})
(filter (fn [[x _]] (= x 18)) input)