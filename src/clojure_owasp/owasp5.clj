(ns clojure-owasp.owasp5)

(def lyrics {:geni-e-o-zepelim "src/clojure_owasp/core.clj"})

(defn get-lyric [lyric-name]
  (->> lyric-name
       keyword
       (get lyrics)
       slurp))

(println (get-lyric "geni-e-o-zepelim"))
;(println (get-lyric "../src/clojure_owasp/core.clj"))



(def permissions {"1234-ABCD" (set [687432])
                  "1515-112D" (set [132421, 175])})

(defn user-can-read-article? [user-id news-id]
  (println "Checking" user-id news-id)
  (-> permissions
      (get user-id)
      (get news-id)))

(println (user-can-read-article? "1234-ABCD" 687432))
(println (user-can-read-article? "1234-ABCD" 687431))

; /news/owasp-new-report-is-out ==> 687432
; /news/owasp-old-report-is-update ==> 687431

;nã estou usando keywords pois é uma simulação de banco
(defn slug-to-id [news-slug]
      (let [db { "/news/owasp-new-report-is-out" 687432
                "/news/owasp-old-report-is-update" 687431
                "/news/old" 132421}]
        (get db news-slug)))

(println (slug-to-id "/news/owasp-new-report-is-out"))

(defn update-article! [news-id]
  (str "updated " news-id))

(defn edit-news [news-slug query-params session-params]
  (if-let [user-id (:user-id session-params)]
    (if-let [news-id (:news-id query-params)]
      (if (user-can-read-article? user-id news-id)
        (update-article! news-id)
        (println "Can not read this article" news-slug news-id))
      (println "News not found" news-slug))
    (println "User not authenticated")))

(println
(edit-news "/news/owasp-new-report-is-out" {:news-id 687432} {:user-id "1234-ABCD"}))

(println
  (edit-news "/news/owasp-new-report-is-out" {:news-id 687431} {:user-id "1234-ABCD"}))