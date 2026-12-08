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
- [ ] Unterschiedliche GamesLibrary-Teststände fachlich zusammenführen und Endstand überprüfen.
- [ ] Mindestens zehn grüne Unit-Tests; mindestens drei mit Mock und `verify`; positive, negative und Grenzfälle; lesbare AAA-Struktur.
- [ ] Echter TDD-Zyklus im Verlauf: zuerst roter Test, danach Implementierung und grüner Test.
- [ ] Integrationstest mit `@SpringBootTest` und H2 grün.
- [ ] Controller-Tests mit `@WebMvcTest`, MockMvc und `@MockitoBean`, mindestens drei Fälle.
- [ ] Postman-Collection und Umgebung in `postman/`, mindestens fünf Tests und grüner Runner-Nachweis.
- [ ] Stabilität und Unabhängigkeit von laufenden Fremddiensten prüfen.
- [ ] Frühere E2E-Aufgabe und manuellen Usability-Test vervollständigen; leere Beobachtungsfelder der alten Testreports mit tatsächlich durchgeführten Tests ausfüllen.

## Pipeline und Berichte

- [ ] Neuer grüner Lauf auf `main`, Link im README; nachvollziehbarer roter Lauf im Verlauf.
- [ ] Abrufbares JaCoCo-Artefakt; Deploy nur nach grünen Tests über `needs`. Übernommenes Echo-Deployment anhand des Auftrags prüfen.
- [ ] Für 5.3 verlangten Screenshot des Laufs mit JaCoCo-Artefakt ergänzen.
- [ ] Einseitiger `docs/testbericht.md`: aktueller Stand, Resultate, Grenzen und Empfehlung; Zahlen mit JaCoCo und CI abgleichen.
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
