(ns boilerplate
  (:require [babashka.cli :as cli])
  (:require [clojure.string :as str])
  (:require [babashka.process :as p])
  (:require [clojure.pprint :as pp])
  )

(defn do-something-risky
  "Simulates an operation that might throw an exception with custom data."
  [value]
  (if (nil? value)

    (throw (ex-info "Value cannot be nil!" {:error-code 172 :reason :invalid-input}))
    (str "Processing: " value)))

(defn main [optmap]
  (try
    (do-something-risky nil)
    (pp/pprint  {:optmap optmap})
    (catch Exception e
      (let  [
             ex-data (ex-data e)
             ;defaults to 1 if no custom code
             error-code (or (:error-code ex-data) 1)
            ]
            (println (str "Caught error: " (.getMessage e)))
            (when ex-data
                  (println (str " Custom data: " ex-data)))
        ;Bash exit codes from `echo $?`,  are limited to a maximum value of 255
        (System/exit error-code)))))

(def cli-spec
  {:switch1
   {:alias :s1
    :coerce :string
    ;:validate :default :require also is there 
    }})

(if (nil? *command-line-args*) nil
  (main (cli/parse-opts *command-line-args* {:spec cli-spec})))
