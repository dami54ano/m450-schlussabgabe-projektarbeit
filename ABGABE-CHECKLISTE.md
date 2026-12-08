# Checkliste Schlussabgabe 90.1

Stand: 08.12.2026. Grundlage: Projektauftrag unter `unterlagen/` und Teams-Anweisung. Details und Belege: [Auftragsabgleich](ABGLEICH-SCHLUSSABGABE.md).

## Sammlung und Organisation

- [x] Alle fünf Originalstände sammeln und Prüfsummen erfassen.
- [x] Neues privates Repository `dami54ano/m450-schlussabgabe-projektarbeit` erstellen.
- [x] Projektauftrag lesen und alle acht Bewertungsgruppen abgleichen.
- [ ] Teammitglieder und Verantwortlichkeiten festhalten; nachvollziehbare Beiträge jeder Person sichern.
- [ ] Lehrperson als Collaborator einladen und Zugriff prüfen.
- [ ] Separate Teststrategie-PDFs, Aufgaben-App-Arbeiten und weitere Modulaufträge ergänzen, soweit nicht enthalten.

## Testkonzept und Tests

- [ ] `docs/testkonzept.md`: sieben Elemente, mindestens drei bewertete Risiken, Teststufen, messbare Abnahmekriterien, Umgebungen; vor Teständerungen nachführen.
- [ ] Methoden aus 3.1/3.2/5.1 auf GamesLibrary anwenden: Äquivalenzklassen, Grenzwerte, Entscheidungstabellen, Abdeckung, Mocks.
- [x] Vorhandene GamesLibrary-Tests zusammenführen; Übernahmen und Abgrenzungen in `docs/test-zusammenfuehrung.md` dokumentieren.
- [x] Mindestens zehn grüne Unit-Testausführungen; mindestens drei mit Mock und `verify`; positive, negative und Grenzfälle vorhanden (29 Unit-Testausführungen, teilweise überlappende Szenarien).
- [ ] Echter TDD-Zyklus im Verlauf: zuerst roter Test, danach Implementierung und grüner Test.
- [x] Integrationstests mit `@SpringBootTest` und H2 grün (lokaler Gesamtlauf: 46 Backend-Tests, 0 Fehler).
- [ ] Controller-Tests mit `@WebMvcTest`, MockMvc und `@MockitoBean`, mindestens drei Fälle.
- [x] Vorhandene Postman-Collection und Umgebung nach `postman/` übernehmen; Newman: 6 Requests, 16 Prüfungen erfolgreich.
- [ ] Zulässigkeit der KI-unterstützten Postman-Vorbereitung mit der Lehrperson klären; ursprünglicher Herkunftshinweis steht in `projekte/Handout-Postman/README.md`.
- [ ] Stabilität und Unabhängigkeit von laufenden Fremddiensten prüfen.
- [x] GamesLibrary-E2E-Suite mit Smoke-Test und eigenen Zusatztests ausführen: 27 Cypress-Tests erfolgreich.
- [ ] Manuellen Usability-Test durchführen; leere Beobachtungsfelder der alten Testreports mit tatsächlich durchgeführten Tests ausfüllen.

## Pipeline und Berichte

- [x] Gemeinsame Backend-/Frontend-Pipeline auf `main` grün; Lauf 48075531532 im Testbericht verlinkt.
- [ ] Nachvollziehbaren roten Pipeline-Lauf für die Schlussabgabe zuordnen; historische Fehler-Versuche liegen in den Original-Repositories.
- [x] JaCoCo-Artefakt vorhanden; Deploy wartet über `needs` auf Backend und Frontend.
- [ ] Prüfen, ob das übernommene Echo-Deployment für die Schlussabgabe genügt.
- [ ] Für 5.3 verlangten Screenshot des Laufs mit JaCoCo-Artefakt ergänzen.
- [x] Kompakter `docs/testbericht.md` mit aktuellen Resultaten, Grenzen und Empfehlung; Backend-/React-Zahlen mit CI und Abdeckung mit lokalem JaCoCo-Bericht abgeglichen.
- [ ] Testbericht nach allen weiteren Arbeiten vor der Schlussabgabe erneut aktualisieren.
- [ ] README «Tests ausführen» inklusive Versionen, Wrapper-Befehlen, JaCoCo-Ort, Badge, Postman-Umgebung und «Hilfsmittel» vervollständigen und in zehn Minuten ausprobieren lassen.

## Review und Debugging

- [ ] Fünf tatsächliche Clean-Code-Befunde beheben; `docs/review-checkliste.md` erstellen.
- [ ] Anderes Team reviewen: mindestens fünf Befunde mit Ort, Prinzip, Schweregrad und konkretem Vorschlag unter `docs/review/` dokumentieren.
- [ ] Befunde am eigenen Code bearbeiten; Commits mit Befundverweis; Re-Review mit Entscheid zu jedem Befund.
- [ ] Eigenen Fork von `bbw-md/GamesLibraryHandout` ergänzen; auf dem bereitgestellten `bug-hunt`-Branch drei Defekte mit je einem Regressionstest beheben.
- [ ] Vierten, eigenen Fehler im Gruppenrepository mit Regressionstest dokumentieren.
- [ ] `docs/debugging.md`: vier echte Einträge mit Reproduktion, Ursache, Fix und Test-/Commit-Verweisen.

## Schlussabgabe und Präsentation

- [ ] Alle geforderten Artefakte an den vorgeschriebenen Pfaden auf `main`; keine Platzhalter als fertige Nachweise ausgeben.
- [ ] Hilfsmittel und frühere KI-Nutzung wahrheitsgemäss ausweisen; Vorgabe «kein LLM-generierter Code» prüfen.
- [ ] Repository-Link und Handout-Fork-Link bis **24.01.2027, 23:59 Uhr (Europe/Zurich)** in Teams einreichen.
- [ ] Präsentation am **26.01.2027**: 1:30 Strategie, 1:30 Pipeline, 1:00 Fazit/Kennzahl, danach eine Frage; alle sprechen, Probelauf durchführen.
- [ ] Bei Bedarf aktualisiertes ZIP erstellen; verbindliche Abgabe über die beiden Repository-Links.
