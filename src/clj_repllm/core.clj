(ns clj-repllm.core
  (:require [clojure.repl :refer [doc source apropos]])
  (:gen-class))

(ns clj-repllm.core
  (:require [clojure.main :as main])
  (:gen-class))

(defn exception-is-unresolved-symbol? [e]
  (and (instance? clojure.lang.Compiler$CompilerException e)
       (let [cause (.getCause e)]
         (->> cause Throwable->map :via first :message
             (re-find #"Unable to resolve symbol")))))

(exception-is-unresolved-symbol? (try (eval '(foo)) (catch Exception e e)))

(defn request-model-defintion [sym context model]
  "Placeholder function to send a request to an LLM model and receive a response.
   In a real implementation, this would involve making an API call to the model with the request and context."
  (println "Requesting model with:" sym context model)
  ;; Simulate a response from the model
  (str "(defn " sym " pass)"))

(defn generate-symbol-defs [expr]
  "Iterate through undefined symbols in expression and have LLM model generate plausible defintions.
   Present user with generated defintions one at a time, along with basic test cases, and ask user to
   confirm or edit them before evaluating the original expression."
  (let [symbols (->> expr
                     (tree-seq coll? seq)
                     (filter symbol?))
        unique-symbols (distinct symbols)]
    (doseq [sym unique-symbols]
      (request-model-defintion sym (str "Context: " expr) "Model: GPT-4"))))


(defn eval-fuzzy
  "Evaluates a Clojure expression in the context of the REPL, returning the result.
   This is a placeholder implementation that simply returns the input expression."
  [expr]
  (try
    (eval expr)
    (catch Exception e
      (if (exception-is-unresolved-symbol? e)
        (generate-symbol-defs expr)
        (eval expr)))))

(defn repl []
  (main/repl
   :init    (fn [] (apply require main/repl-requires))
   :prompt  (fn [] (print "=> ") (flush))
   :read    main/repl-read
   :eval    eval-fuzzy
   :print   prn
   :caught  main/repl-caught))

(defn -main
  "Launches a full Clojure REPL, identical to `clj`."
  [& _args]
  (repl))
