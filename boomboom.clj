#!/usr/bin/env bb
;usage bb boomboom.clj --s1  "he said \"good bye\"" --s2 "20" --s3 "34.56""
(ns boomboom
(:require [babashka.cli :as cli])
(:require [clojure.string :as str])
(:require [babashka.process :as p])
(:require [clojure.pprint :as pp])
)

(defn main [optmap]

  (let
    [
     escaped-arg
     (str/replace (:s1 optmap) #"[\"]" "\\\"")
    ]

    (pp/pprint {:optmap optmap :same

    (with-out-str
      (pp/pprint optmap))
                })
    (println  "Hello! What's your name?")
    (def user-name  (read-line))
    (println  (str  "Nice to meet you, " user-name  "!"))
  )
)



(def cli-spec
  {:switch1
   {:alias :s1
    :coerce :string
    ;:validate :default :require also is there refer
    }
   :switch2
   {:alias :s2
    :coerce :int}
   :switch3
   {:alias :s3
    :coerce :float}
   })

(if (nil? *command-line-args*)
          nil
          (main (cli/parse-opts *command-line-args*  {:spec cli-spec})))
