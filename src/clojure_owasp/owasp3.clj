(ns clojure-owasp.owasp3
  (:require [crypto.password.bcrypt :as password]))

(def database (atom {}))
(defn add [table document]
  (swap! database update-in [table] conj document))

(defn read-file [filename]
  (-> filename
      slurp
      clojure.string/split-lines))

(def common (read-file "src/common.txt"))
(println common)

(defn is-common [password]
  (some #(= password %) common))

(println (is-common "senha") (is-common "ahnes"))

(defn register-new-user! [username password]
  (if (is-common password)
    (throw (Exception. "Senha muito simples")))
  (let [encrypted (password/encrypt password)]
    (add :users {:username username, :password encrypted})))

(println
  (register-new-user! "mateus.bernadete" "banana"))
(println
  (register-new-user! "sara" "senhaakaka"))


(defn continue [chain path parameters]
  (if chain
    (let [next-one (first chain)]
      (next-one (rest chain) path parameters))))

(defn execution-layer [chain path parameters]
  (println "Executing for path" path))

(defn do-upload [parameters])
(println "dealing with upload")

(defn upload-layer [chain path parameters]
  (if (:upload-file parameters)
    (do-upload parameters))
  (continue chain path parameters))

(defn log-layer [chain path parameters]
  ;Esse log é perigoso... por causa dos parametros
  (println path parameters)
  (continue chain path parameters))

(defn service [path parameters]
  (let [chain [log-layer upload-layer execution-layer]]
    (continue chain path parameters)))

(service "/upload" {:upload-file "hi.txt"})
(service "/login" {:password "password"})







