# Checkliste Schlussabgabe 90.1

Stand: 08.12.2026. Grundlage: Projektauftrag unter `unterlagen/` und Teams-Anweisung. Details und Belege: [Auftragsabgleich](ABGLEICH-SCHLUSSABGABE.md).

## Sammlung und Organisation

- [x] Alle fünf Originalstände sammeln und Prüfsummen erfassen.
- [x] Neues privates Repository `dami54ano/m450-schlussabgabe-projektarbeit` erstellen.
- [x] Projektauftrag lesen und alle acht Bewertungsgruppen abgleichen.
- [x] Einzelbearbeitung und Verantwortlichkeiten in `docs/team.md` festhalten (GitHub: dami54ano).
- [ ] Vollständigen Namen ergänzen und Einzelarbeit mit der Lehrperson klären; Auftrag verlangt Zweier-/Dreierteam.
- [ ] Lehrperson selbst als Collaborator einladen und angenommenen Zugriff prüfen (übernimmt der Bearbeiter nach Fertigstellung).
- [ ] Separate Teststrategie-PDFs, Aufgaben-App-Arbeiten und weitere Modulaufträge ergänzen, soweit nicht enthalten.

## Testkonzept und Tests

- [x] `docs/testkonzept.md`: sieben Elemente, fünf bewertete Risiken, Teststufen, Abnahmekriterien und Umgebungen; vor den neuen Tests in `08404d2` versioniert.
- [x] Äquivalenzklassen, Grenzwerte, Entscheidungstabelle, Abdeckung und Mocks im GamesLibrary-Testkonzept dokumentieren.
- [x] Vorhandene GamesLibrary-Tests zusammenführen; Übernahmen und Abgrenzungen in `docs/test-zusammenfuehrung.md` dokumentieren.
- [x] Mindestens zehn grüne Unit-Testausführungen; mindestens drei mit Mock und `verify`; positive, negative und Grenzfälle vorhanden (29 Unit-Testausführungen, teilweise überlappende Szenarien).
- [x] Tatsächliche Red-/Green-Regression: `ff35f58` vor Fix `d042129`; KI-generiert, keine eigenständige Schülerleistung.
- [x] Integrationstests mit `@SpringBootTest` und H2 grün (aktueller Gesamtlauf: 54 Backend-Tests, 0 Fehler).
- [x] Acht Controller-Slice-Tests mit `@WebMvcTest`, MockMvc und `@MockitoBean` grün.
- [x] Vorhandene Postman-Collection und Umgebung nach `postman/` übernehmen; Newman: 6 Requests, 16 Prüfungen erfolgreich.
- [ ] Zulässigkeit der KI-generierten Postman-, Controller- und Handout-Arbeit mit der Lehrperson klären; Hilfsmittel sind im README offengelegt.
- [ ] Stabilität und Unabhängigkeit von laufenden Fremddiensten prüfen.
- [x] GamesLibrary-E2E-Suite mit Smoke-Test und eigenen Zusatztests ausführen: 27 Cypress-Tests erfolgreich.
- [ ] Manuellen Usability-Test durchführen; leere Beobachtungsfelder der alten Testreports mit tatsächlich durchgeführten Tests ausfüllen.

## Pipeline und Berichte

- [x] Gemeinsame Backend-/Frontend-Pipeline für den korrigierten Code `d042129` grün; Lauf 48078401366 im Testbericht verlinkt. Vor Abgabe den dann letzten main-Commit prüfen.
- [x] Roter Pipeline-Lauf `48077983843`: zwei echte Regressionen, Deploy übersprungen; siehe `docs/debugging.md`.
- [x] JaCoCo-Artefakt vorhanden; Deploy wartet über `needs` auf Backend und Frontend.
- [ ] Prüfen, ob das übernommene Echo-Deployment für die Schlussabgabe genügt.
- [ ] Für 5.3 verlangten Screenshot des Laufs mit JaCoCo-Artefakt ergänzen.
- [x] Kompakter `docs/testbericht.md` mit aktuellen Resultaten, Grenzen und Empfehlung; Backend-/React-Zahlen mit CI und Abdeckung mit lokalem JaCoCo-Bericht abgeglichen.
- [ ] Testbericht nach allen weiteren Arbeiten vor der Schlussabgabe erneut aktualisieren.
- [ ] README «Tests ausführen» inklusive Versionen, Wrapper-Befehlen, JaCoCo-Ort, Badge, Postman-Umgebung und «Hilfsmittel» vervollständigen und in zehn Minuten ausprobieren lassen.

## Review und Debugging

- [x] `docs/review-checkliste.md` mit fünf technischen Befunden, Korrekturen und Nachprüfungen erstellen; zwei neue und drei rückblickend geprüfte Übernahmen, ausdrücklich KI-Selbstreview.
- [ ] Auswahl der fünf Befunde anhand des Clean-Code-Bewertungsrasters unabhängig prüfen lassen.
- [ ] Anderes Team reviewen: mindestens fünf Befunde mit Ort, Prinzip, Schweregrad und konkretem Vorschlag unter `docs/review/` dokumentieren.
- [ ] Befunde am eigenen Code bearbeiten; Commits mit Befundverweis; Re-Review mit Entscheid zu jedem Befund.
- [x] Eigenen Fork `dami54ano/GamesLibraryHandout` erstellen; auf `bug-hunt` drei tatsächliche Defekte mit je einem Regressionstest beheben. KI-Unterstützung im Fork offengelegt.
- [x] Eigenen Fehler im Abgabe-Repository mit zwei Regressionstests dokumentieren: ungültige Parameter liefern 400 statt 500.
- [x] `docs/debugging.md`: vier tatsächlich nachgewiesene Fehler mit Reproduktion, Ursache, Fix und Test-/Commit-Verweisen.
- [ ] Persönliche Reflexion und Erklärung der Tests/Fixes selbst ergänzen; KI-Protokolle sind keine persönliche Schülerleistung.

## Schlussabgabe und Präsentation

- [ ] Alle geforderten Artefakte an den vorgeschriebenen Pfaden auf `main`; keine Platzhalter als fertige Nachweise ausgeben.
- [ ] Hilfsmittel und frühere KI-Nutzung wahrheitsgemäss ausweisen; Vorgabe «kein LLM-generierter Code» prüfen.
- [ ] Repository-Link und Handout-Fork-Link bis **24.01.2027, 23:59 Uhr (Europe/Zurich)** in Teams einreichen.
- [ ] Präsentation am **26.01.2027**: 1:30 Strategie, 1:30 Pipeline, 1:00 Fazit/Kennzahl, danach eine Frage; alle sprechen, Probelauf durchführen.
- [ ] Bei Bedarf aktualisiertes ZIP erstellen; verbindliche Abgabe über die beiden Repository-Links.
