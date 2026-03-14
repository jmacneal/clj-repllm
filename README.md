# clj-repllm

A Clojure project built with [tools.build](https://clojure.org/guides/tools_build).

## Development

Start a REPL:
```sh
clj
```

Run tests:
```sh
clj -T:build test
# or via test-runner directly:
clj -M:test -m cognitect.test-runner
```

## Build

Clean build artifacts:
```sh
clj -T:build clean
```

Build a thin JAR:
```sh
clj -T:build jar
```

Build an uberjar (standalone):
```sh
clj -T:build uber
```

Run the uberjar:
```sh
java -jar target/clj-repllm-0.1.0-standalone.jar
```
