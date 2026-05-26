(ns clojure-owasp.owasp2
  (:require [crypto.password.bcrypt :as password]))

(def database (atom {}))
(defn add [table document]
  (swap! database update-in [table] conj document))

(defn register-new-user! [username password]
  (add :users {:username username, :password password}))

; (println
;(register-new-user! "mateus.bernadete" "banana"))

(def encrypted-password (password/encrypt "banana"))
(println encrypted-password)

(println
  (password/check "banana" encrypted-password))

(defn register-new-user! [username password]
  (let [encrypted (password/encrypt password)]
    (add :users {:username username, :password encrypted})))

; (println
;(register-new-user! "mateus.bernadete" "banana"))
; (println
  ;(register-new-user! "sara" "senha"))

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
  (register-new-user! "sara" "senha123"))
