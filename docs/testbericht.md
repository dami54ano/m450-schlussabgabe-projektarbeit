# Testbericht – GamesLibrary

Stand: 08.12.2026, zusammengeführter Code: `abab327`. Geprüft auf Windows mit Temurin 26.0.2, Maven 3.9.16, Node 22.16.0 und Newman 6.2.1. [Messwerte aus den Reports](nachweise/testresultate.json), [Herkunft und Übernahmen](test-zusammenfuehrung.md).

| Prüfung | Ergebnis |
|---|---|
| Backend: `mvnw.cmd -B clean verify`, Profil `h2` | 46 Tests, 0 Fehler, 0 Fehlschläge, 0 übersprungen |
| Postman über Newman, frischer Server mit Beispieldaten | 6 Requests, 16 Prüfungen, 0 Fehler; vorab ein GET zum Aufwärmen |
| React in GitHub Actions | 3 Testdateien, 5 Tests erfolgreich, auf zwei Shards verteilt |
| Frontend-Build und Prüfung des Build-Artefakts | In GitHub Actions erfolgreich |
| Cypress lokal: `npm run e2e` | 8 Testdateien, 27 Tests erfolgreich, 0 fehlgeschlagen/übersprungen |

[Gemeinsamer CI-Lauf](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/runs/48075531532): Backend, Frontend-Build, beide Jest-Shards und Deploy erfolgreich. Der Deploy-Job wartet auf beide Testbereiche; Cypress und Postman sind lokale Nachweise.

Die Backend-Suite umfasst 29 Unit-Testausführungen (zwei sich überschneidende GameService-Varianten, GameBadges und TitleNormalizer), 16 Integrations-/Security-Tests und einen Spring-Kontexttest. Die Anzahl entspricht nicht 46 unterschiedlichen Anforderungen. Geprüft werden unter anderem CRUD, Suche, Validierung, fehlerhaftes JSON, CORS und die 30-Tage-Grenze bei Badges. Die bestehende JSON-Fehlerbehandlung aus dem Unit-Projekt wurde übernommen; `malformedJsonReturnsBadRequestInsteadOfServerError` bestätigt HTTP 400.

JaCoCo nach diesem Backend-Lauf: **75,42 % Instructions** (316 von 419), **100 % Branches** (10 von 10), **67,42 % Lines** (60 von 89). Bericht: `backend/target/site/jacoco/index.html`. Die geringe Zahl gemessener Branches und deren volle Abdeckung bedeuten keine vollständige Prüfung aller Anforderungen. Beispielsweise sind externe Steam-Aufrufe und weitere Fehlerantworten nicht umfassend abgedeckt.

**Empfehlung:** Die zusammengeführten Tests als gemeinsame Grundlage verwenden. Noch keine abschliessende Freigabe zur Schlussabgabe: Controller-Slice-Tests, Testkonzept, Team-Review und Debugging-Auftrag abschliessen. Die 500-ms-Prüfung der Postman-Collection kann von Last und Kaltstart beeinflusst werden. Die formale Zulässigkeit der ausdrücklich KI-unterstützten Postman-Arbeit muss geklärt werden.

Dieser Bericht wurde mit Codex aus den tatsächlich ausgeführten Prüfungen erstellt. Er ersetzt keine persönliche Reflexion oder ein Team-Review.
