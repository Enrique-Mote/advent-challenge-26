(ns advent-challenge-26.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [advent-challenge-26.core :as core]
            [clojure.string :as str]))

(deftest second-challenge-test
  (testing "Samples for Second Challenge"

    (is (= 16 (core/calculate-waypoint-path (str/split "obbvb" #"") core/fixed-traypoints-pattern 0)))
    (is (= 11 (core/calculate-waypoint-path (str/split "roygbv" #"") core/fixed-traypoints-pattern 0)))
    (is (= 30 (core/calculate-waypoint-path (str/split "vbgyor" #"") core/fixed-traypoints-pattern 0)))
    (is (= 35 (core/calculate-waypoint-path (str/split "vvvvvv" #"") core/fixed-traypoints-pattern 0)))
    (is (= 3527 (core/calculate-waypoint-path (str/split "rbvvbgvvvbbgorrbrrgvvbvrbrvbbgobvrbvbboggovvgovorbvvobrrrvgrbbovbvbbvovvgvbbvrgbbobvbrrbogobbobgrbvgbvrrvgvvbvbrovbvboovoovbgbboovoobobobvovogvrobvvvvvvbvrbvbbooroogobrorvobrovovgbvbvbborrrbvrorobvogvvrvbgbbvbrgboobbrgbvbrvbggbogovrvrvrbvbvvvbvogrvbvrvorovbvorobovrvogrvrgbgvvrrbrbvvvbvvovvorrvbvbrvbvogvgvrrggrgrvbgvbbvobrogrbbvrrggobvvvbvvbgbrvgovbbgrbvgrvobvbbbvrgovrvbbvooobrrrrgvvbgooggrvvbvrobvrvbobvbvrorbvoobrbrvvvoooovoggbbborgrgobvgorobvvbvborgvovvrrrgvgvbgobobobvborgrbvovovvvbvgrrbvbggbrvobogovvrvvgvrbvgvobvvbbbrrvrgbvvbovbbgvobvvgbbovrogbogbvgbbbvvvobrbvvbgvvboboggbbrborbbbvbvbobogovvvboovbvbrvovvgbbrroroobobvbgvrgbroogrovbrrrbobvvrobbgogrbrvvbrggvvrogoorvvovbggbovvgvbvrorvbovrvboorbrvbrrborbvovrvbovvvbvbrbrvvgorvbovbvvbgorvvvvbrorvgrovvvrbbbvggobbvobvvbbgbbrbgboogrobrooobbogbgbovovrbvvogrrrvvrbbvvbrovogogobrvgvovbovogbrovbobrobrvvbooovvobbvvgbgboobbrvbbovvbbrvbbbovvbobooovvbobgvvvovvggrvbrbbbvbvbrbogbrgvgovrvbrgvovbrvvvvovovvvvorrbvgogrvbbbrborrvbvvogvv" #"") core/fixed-traypoints-pattern 0)))))
