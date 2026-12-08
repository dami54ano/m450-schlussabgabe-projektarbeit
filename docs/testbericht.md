# Testbericht – GamesLibrary

Stand: 08.12.2026. Aktueller Backend-Code: `d042129`; Frontend-/Postman-Nachweise vom unveränderten Stand `abab327`. Geprüft auf Windows mit Temurin 26.0.2, Maven 3.9.16, Node 22.16.0 und Newman 6.2.1. [Aktuelle Backend-Messwerte](nachweise/abschluss-tests.json), [frühere Gesamtnachweise](nachweise/testresultate.json), [Herkunft und Übernahmen](test-zusammenfuehrung.md).

| Prüfung | Ergebnis |
|---|---|
| Backend: `mvnw.cmd -B clean verify`, Profil `h2` | 54 Tests, 0 Fehler, 0 Fehlschläge, 0 übersprungen |
| Handout-Fork `bug-hunt`, `58a12d0`: `mvnw.cmd -B clean verify` | 4 Tests, davon 3 neue Regressionen, alle grün |
| Postman über Newman, frischer Server mit Beispieldaten | 6 Requests, 16 Prüfungen, 0 Fehler; vorab ein GET zum Aufwärmen |
| React in GitHub Actions | 3 Testdateien, 5 Tests erfolgreich, auf zwei Shards verteilt |
| Frontend-Build und Prüfung des Build-Artefakts | In GitHub Actions erfolgreich |
| Cypress lokal: `npm run e2e` | 8 Testdateien, 27 Tests erfolgreich, 0 fehlgeschlagen/übersprungen |

[Gemeinsamer CI-Lauf](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/runs/48075531532): Backend, Frontend-Build, beide Jest-Shards und Deploy erfolgreich. Der Deploy-Job wartet auf beide Testbereiche; Cypress und Postman sind lokale Nachweise.

Die Backend-Suite umfasst 29 Unit-Testausführungen (zwei sich überschneidende GameService-Varianten, GameBadges und TitleNormalizer), acht Controller-Slice-Tests, 16 Integrations-/Security-Tests und einen Spring-Kontexttest. Die Anzahl entspricht nicht 54 unterschiedlichen Anforderungen. Geprüft werden CRUD, Suche, Validierung, fehlerhaftes JSON, CORS, die 30-Tage-Grenze bei Badges und fehlerhafte Anfrageparameter. Die Slices benötigen keine Datenbank und prüfen HTTP/JSON-Verträge sowie Service-Aufrufe.

JaCoCo nach dem aktuellen Backend-Lauf: **75,71 % Instructions** (321 von 424), **100 % Branches** (10 von 10), **67,78 % Lines** (61 von 90). Bericht: `backend/target/site/jacoco/index.html`. Die Zeilenabdeckung stieg von 67,42 % auf 67,78 %; der neue Parameter-Handler wird ausgeführt. Die geringe Zahl gemessener Branches und deren volle Abdeckung bedeuten keine vollständige Prüfung aller Anforderungen. Externe Steam-Aufrufe und weitere Fehlerantworten sind nicht umfassend abgedeckt.

Testkonzept und vier Debugging-Einträge sind vorhanden. Der [rote CI-Lauf](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/runs/48077983843) beweist die beiden Parameterfehler vor dem Fix und das Überspringen von Deploy. Der anschliessende [grüne CI-Lauf für d042129](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/runs/48078401366) bestätigt den korrigierten Code; `jacoco-backend` (222935 Bytes) und `frontend-build` (111271 Bytes) sind als Artefakte vorhanden. Siehe [Debugging-Protokoll](debugging.md).

**Empfehlung:** Technisch sind die neuen Tests lokal grün. Noch keine abschliessende Freigabe zur Schlussabgabe: echtes Peer-/Re-Review, persönliche Reflexion, Einzelarbeitsklärung und Lehrerzugriff fehlen. Die 500-ms-Prüfung in Postman ist lastabhängig. Die formale Zulässigkeit des KI-generierten Codes muss geklärt werden; die technische Funktionsfähigkeit hebt das Verbot im Auftrag nicht auf.

Dieser Bericht wurde mit Codex aus den tatsächlich ausgeführten Prüfungen erstellt. Er ersetzt keine persönliche Reflexion oder ein Team-Review.
