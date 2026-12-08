# Postman-Tests

1. Backend mit JDK 26 starten: im Ordner `backend` den Befehl `./mvnw.cmd spring-boot:run` ausführen.
2. `GamesLibrary.postman_collection.json` und `lokal.postman_environment.json` in Postman importieren.
3. Umgebung **lokal** auswählen (`baseUrl`: `http://localhost:8080`).
4. Vor dem Runner einmal `http://localhost:8080/api/games` öffnen und die Antwort abwarten (Aufwärmaufruf).
5. Alle sechs Requests in ihrer Reihenfolge mit einer Iteration im Collection Runner ausführen. Erwartet werden 16 erfolgreiche Prüfungen.

Die Collection verwendet die Beispieldaten aus `backend/src/main/resources/data.sql`. Sie prüft Liste, Suche mit und ohne Treffer, unbekannte ID, ungültigen POST sowie das Schema eines Spiels. Die Zeitprüfung verlangt weniger als 500 ms im aufgewärmten Betrieb; sie ist weiterhin lastabhängig. Beim README-Test am 08.12.2026 scheiterte der erste kalte Aufruf mit 557 ms. Die Prüfung wurde nicht entfernt oder abgeschwächt.

Alternativ aus der Repository-Wurzel, bei laufendem Backend und installiertem Node.js 22:

```powershell
Invoke-RestMethod http://localhost:8080/api/games | Out-Null
npx --yes newman@6.2.1 run postman/GamesLibrary.postman_collection.json -e postman/lokal.postman_environment.json
```

## Herkunft

Unverändert aus dem bereits vorhandenen lokalen Projekt `../GamesLibraryHandout/postman/` übernommen. Die Originaldokumentation und historischen Ergebnisse stehen unter [projekte/Handout-Postman](../projekte/Handout-Postman/README.md). Dort wird ausdrücklich festgehalten, dass diese Vorbereitung mit KI-Unterstützung erstellt wurde und die formale Vorgabe zum Verbot LLM-generierten Codes nicht erfüllt. Die Zulässigkeit für die Abgabe muss mit der Lehrperson geklärt werden.

Die Swagger-/OpenAPI-Erweiterungen dieses anderen lokalen Projekts sind nicht Bestandteil der Testzusammenführung. Historische Swagger-Nachweise im Archiv beziehen sich auf dieses ursprüngliche Projekt.
