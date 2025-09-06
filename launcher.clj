#!/usr/bin/env bb
(ns oscript1
(:require [babashka.cli :as cli])
(:require [clojure.string :as str])
(:require [babashka.process :as p])
(:require [clojure.pprint :as pp])
)


(do
(def SMALL-DELAY (long 100))
(def DELAY (long 200))
(def MEDIUM-DELAY (long 1000))
(def BUILD-DELAY (long 45000)))

(def GLOBAL-TARGET (atom "") )

(def ts #(p/sh "tmux" "send-keys" "-t" @GLOBAL-TARGET % "Enter"))
(def tsne #(p/sh "tmux" "send-keys" "-t" @GLOBAL-TARGET %))

(defn detach-all-except [no-detach-set]
(doseq
  [
   session
   (->>
     (->
     (p/sh "tmux" "ls" )
     :out
     (str/split #"\n")
     )
     (map (fn [x]
           (get (re-matches #"(^.*?)[:].*$" x) 1)
           ))
     (filter (fn [x] (not (contains? no-detach-set  x))))
     )
  ]
  (p/sh "tmux" "detach" "-s" session)
)
)
;comment block
(comment
  "hello"
  (tsne "echo hello")
  (ts "echo hello")
  (tsne "echo hello")
  (ts "echo hello")
  (tsne "echo hello")
  (ts "echo hello")
  (ts "echo hello")
  (ts "echo hello")
  (ts "echo hello")
  (ts "hello")
  (tsne "jsjs")
)
