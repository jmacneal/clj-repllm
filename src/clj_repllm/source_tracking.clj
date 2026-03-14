(ns clj-repllm.source-tracking)

(defmacro defn [name doc-string? attr-map? [params*] prepost-map? body]
  `(do
     (clojure.core/defn ~name ~doc-string? ~attr-map? ~params* ~prepost-map? ~@body)
     (alter-meta! #'~name assoc :source (str "(defn " '~name " " '~@body ")"))
     #'~name))

(defn print-source [f]
  (if-let [src (:source (meta f))]
    (println src)
    (println "No source available (was it defined with tracking enabled?)")))
(ns clj-repllm.source-tracking)