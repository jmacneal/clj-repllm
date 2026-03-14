(ns clj-repllm.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [clj-repllm.core :as core]))

(deftest placeholder-test
  (testing "placeholder"
    (is (= 1 1))))
