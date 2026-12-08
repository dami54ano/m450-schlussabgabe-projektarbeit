# Abgleich mit Projektauftrag 90.1

Stand: 08.12.2026. Grundlage: `unterlagen/90.1_Projektauftrag_Testartefakte_GamesLibrary_5IA23a.pdf`, insbesondere Seiten 3, 5, 7 und 8, sowie die Teams-Anweisung. Statische Prüfung der fünf in `quellen.json` festgehaltenen Stände und ihrer lokalen Git-Historien. Keine erneute Ausführung der Anwendungstests, keine Bestätigung aktueller GitHub-Läufe. «Vorhanden» bedeutet deshalb nicht automatisch «Bewertungskriterium erfüllt».

## Nachtrag: Zusammenführung am 08.12.2026

Die folgende ursprüngliche Bestandsaufnahme beschreibt den Stand **vor** der Testzusammenführung. Inzwischen wurden die vorhandenen GamesLibrary-Tests übernommen und eine weitere lokale Postman-Arbeit gefunden. Erfolgreich: 46 Backend-Tests, 5 React-Tests, 27 Cypress-Tests sowie 6 Postman-Requests mit 16 Prüfungen. Die gemeinsame CI ist grün. Aktuelle Resultate stehen im [Testbericht](docs/testbericht.md), Herkunft und Anpassungen in der [Zusammenführung](docs/test-zusammenfuehrung.md). Die [Checkliste](ABGABE-CHECKLISTE.md) ist nachgeführt. Die ausdrückliche KI-Herkunftsangabe der Postman-Arbeit bleibt bestehen; ihre formale Zulässigkeit ist offen.

## Weiterer Nachtrag: technische Ergänzungen am 08.12.2026

Testkonzept (vor neuen Tests committed), acht echte Controller-Slices und vier nachvollziehbare Debugging-Einträge sind jetzt vorhanden. Aktuell 54 Backend-Tests grün; grüner CI-Lauf `48078401366` folgt auf den echten roten Lauf `48077983843`. Der eigene [Handout-Fork, bug-hunt](https://github.com/dami54ano/GamesLibraryHandout/tree/bug-hunt) enthält drei durch rote Tests nachgewiesene und anschliessend behobene Defekte, Gesamtlauf vier Tests grün. Die Review-Checkliste enthält ein ausdrücklich als KI-Selbstreview bezeichnetes technisches Review und eine separate leere Peer-/Re-Review-Vorlage.

Der Bearbeiter arbeitet allein und lädt die Lehrperson später selbst ein; siehe [Teamangaben](docs/team.md). Echtes Fremdreview, persönlicher Name/Reflexion, Genehmigung der Einzelarbeit und Lehrerzugriff bleiben offen. Neue Tests und Fixes sind KI-generiert und offengelegt. Damit ist die Hilfsmittelvorgabe nicht erfüllt; technische Fertigstellung bedeutet keine formale Abgabefreigabe. Die nachfolgende ursprüngliche Bestandsaufnahme bleibt als historische Grundlage erhalten; den aktuellen Bearbeitungsstand zeigt die Checkliste.

## Abgabeform und Termine (Auftragsvorgaben)

- Neues privates Gruppenrepository, Abgabestand auf `main`, Lehrperson als Collaborator.
- Abgabe in Teams: Repository-Link und zusätzlich Link zum eigenen Fork von `bbw-md/GamesLibraryHandout` mit `bug-hunt`-Regressionstests.
- Schlussabgabe: Sonntag, **24.01.2027, 23:59 Uhr**, Europe/Zurich; mehrere Übermittlungen erlaubt.
- Präsentation: Dienstag, **26.01.2027**, vier Minuten plus eine Frage, alle Teammitglieder sprechen.
- Teams-Termine sind massgebend. Die Kurzbeschreibung «bis 8.1» bezeichnet den Auftrag; die PDF nennt weitere Meilensteine bis Januar.

## Anforderungsabgleich

| Bereich | Gefordert | Nachweis in der Sammlung | Noch zu erledigen |
|---|---|---|---|
| Testkonzept (4 Punkte) | `docs/testkonzept.md`: sieben Elemente; mindestens drei bewertete Risiken mit Teststufen; messbare Abnahmekriterien und Umgebungen; vor Teständerungen nachführen | Teststrategie zu Bank/Autovermietung; separate PDFs werden erwähnt, fehlen aber | GamesLibrary-spezifisches Konzept und Nachführung nicht gefunden. Teamrollen klären; fehlende frühere Unterlagen ergänzen. |
| Unit-Tests (5 Punkte) | Mindestens zehn grüne Tests; mindestens drei mit Mock und `verify`; positive, negative und Grenzfälle; lesbares AAA; echter Rot-Grün-TDD-Verlauf | TDD-Projekt: neun GameService-Tests, fünf GameBadges-Tests sowie TitleNormalizer-Tests; `@Mock`, `@InjectMocks`, `when` und `verify` vorhanden. Feste Clock und 30-/31-Tage-Grenzen vorhanden | Neu ausführen; Testfälle der gewählten Endfassung zuordnen. TDD-Verlauf noch nicht nachgewiesen, siehe unten. |
| Integration und Schnittstellen (4 Punkte) | `@SpringBootTest` mit H2; Controller-Test mit drei Fällen; Postman mit mindestens fünf Tests; stabil ohne Fremddienste | TDD-Projekt: GameApiIntegrationTest mit vier Fällen und H2-Profil. Unit-Tests/CI-Projekt: CRUD- und Security-Integrationstests | Kein `@WebMvcTest`/`@MockitoBean` gefunden. Postman-Collection und Umgebung fehlen. Endfassung und Fremddienst-Isolation prüfen. |
| Pipeline (4 Punkte) | `.github/workflows/ci.yml`, grün auf main; roter Lauf im Verlauf; JaCoCo-Artefakt; Deploy mit `needs` | TDD-Workflow enthält `verify`, H2-Profil, JaCoCo-Upload und `needs: test`. Alte Rot-/Grün-Commits vorhanden | Neuer grüner Lauf und Fehler-Nachweis im neuen Repository; Artefakt prüfen. Der derzeitige Deploy-Schritt ist nur `echo`, kein JAR-Upload. |
| Review (4 Punkte) | Fünf Clean-Code-Befunde behoben; Review eines anderen Teams mit fünf Befunden (Ort, Prinzip, Schweregrad, Vorschlag); Re-Review mit Entscheid je Befund; sachliche Vorschläge | Keine Review-Checkliste oder Review-Protokolle gefunden | `docs/review-checkliste.md` und echte Protokolle unter `docs/review/`; Partnerteam organisieren, Umsetzung und Re-Review mit Commit-Verweisen. |
| Fehleranalyse und Bericht (3 Punkte) | Einseitiger `docs/testbericht.md` mit Empfehlung, passende JaCoCo-/Pipeline-Zahlen; `docs/debugging.md` mit vier Fehlern und Regressionstests | Historischer TESTREPORT im Unit-/CI-Projekt; TDD-README mit historischen 25 Tests, 56,04 % Instruction Coverage und Issue #2 | Aktuellen gemeinsamen Bericht erstellen. Drei echte Defekte im Handout-Fork auf `bug-hunt`, ein eigener Fehler im Gruppenrepo; Reproduktion, Ursache, Fix und Regressionstest dokumentieren. Fork unbekannt. |
| Qualität und Prozess (3 Punkte) | README «Tests ausführen» in zehn Minuten nachvollziehbar; Voraussetzungen/Versionen, Befehle, JaCoCo-Ort, Badge, Postman, Hilfsmittel; Beiträge aller Teammitglieder; kein LLM-generierter Code | Einzelne Setup-Anleitungen und KI-Angaben vorhanden; Quellhistorien gesichert | Teamnamen und Beiträge prüfen. Vollständige Anleitung für den Endstand; Hilfsmittel wahrheitsgemäss ausweisen. Keine Gesamtfreigabe zur Herkunft des vorhandenen Codes möglich. |
| Präsentation (5 Punkte) | Strategie erklären, Pipeline zeigen, Kennzahl deuten, Frage beantworten, Zeit einhalten | Noch kein Präsentationsnachweis | 1:30 Strategie + 1:30 Pipeline + 1:00 Fazit; danach eine Frage. Rot-/Grün-Screenshot als Plan B, Probelauf und Redeanteile planen. |

Die sieben Elemente des Testkonzepts sind: Teststrategie/Funktionen/Risiken/Teststufen; Rollen; Infrastruktur; Entwicklungsvorgehen/Testobjekte; Testfallerstellung; Durchführung/Abnahmekriterien; Fehlerbehandlung mit Issue-Vorlage und Schweregraden. Äquivalenzklassen, Grenzwerte und Entscheidungstabellen auf die GamesLibrary anwenden.

## Wichtige Unterschiede der vorhandenen Stände

1. **MockMvc ist nicht automatisch ein Controller-Slice-Test.** Die vorhandenen GameControllerIT- und GameApiIntegrationTest-Klassen nutzen `@SpringBootTest`. Der Auftrag verlangt zusätzlich `@WebMvcTest`, MockMvc und `@MockitoBean`.
2. **Ein künstlich roter Test beweist noch kein TDD.** Im TDD-Repository verändert Commit `46029f3` nur die erwartete Schreibweise in TitleNormalizerTest; `38fe117` setzt sie zurück. Das belegt einen Fehler-Versuch, aber keine Implementierung nach einem zuerst geschriebenen Test. Einen echten noch offenen Fall zuerst als fehlschlagenden Test committen und danach selbst implementieren; keine rückwirkende Historie erfinden.
3. **Die GamesLibrary-Stände sind nicht austauschbar.** Unit-Tests und modul-450-ci-testing enthalten CRUD-/Security-Tests sowie eigene Cypress-Tests, die im TDD-Stand fehlen. Der TDD-Stand enthält dafür TitleNormalizer, GameBadges und JaCoCo. Daher bleiben alle Stände vollständig erhalten. Eine fachliche Übernahme benötigt Prüfung der unterschiedlichen Implementierungen und erneute Tests.
4. **Historische Zahlen gehören zu ihrem Commit.** Die 22 Backend-/27 Cypress-Tests des Unit-Berichts und die 25 Tests des TDD-Berichts dürfen nicht als Gesamtzahl eines neuen Standes addiert werden.
5. **Archivierte Dateien ersetzen keine aktive Pipeline.** Nur `.github/workflows` an der Repository-Wurzel ist aktiv. Alte Läufe liegen weiterhin in ihren Original-Repositories.
6. **ZIP und Git-Historie erfüllen unterschiedliche Zwecke.** Das ZIP transportiert Dateien. Teambeiträge, TDD und Review-Commits müssen im Repository-Verlauf nachvollziehbar bleiben; lokale Originalklone enthalten die bisherigen Historien.

## Hilfsmittelregel und Eigenleistungen

PDF Seite 5: «Kein LLM-generierter Code und keine LLM-Agentennutzung für Code.» Codereviews und Hinweise sind mit Offenlegung im README erlaubt; den Code schreiben die Lernenden selbst. Die Dokumente enthalten bereits Angaben zu früherer KI-Unterstützung. Aus diesen Angaben allein lässt sich die Zulässigkeit aller bisherigen Arbeiten nicht feststellen. Herkunft und erlaubten Umgang mit früheren Arbeiten bei Unklarheit mit der Lehrperson klären; bestehende Angaben nicht entfernen.

Dieser Abgleich und die Sammlungsorganisation wurden mit Codex erstellt. Sie sind Arbeitshilfen, keine behaupteten Team-Reviews, Testergebnisse, abgeschlossenen Fehlerbehebungen oder selbst verfassten Abgabeartefakte.

## Reihenfolge bis zur Schlussabgabe

1. Gemeinsames privates Repository und Team festlegen; alle bestehenden Arbeiten, PDFs und den Handout-Fork identifizieren. Originalhistorien erhalten.
2. GamesLibrary-Endstand wählen und Testkonzept vor weiteren Teständerungen selbst nachführen. Unterschiedliche vorhandene Tests anhand ihrer Anforderungen zusammenführen und prüfen.
3. Postman (Meilenstein 06.12.) und Controller-Tests/Testbericht (13.12.) vervollständigen.
4. Fünf Clean-Code-Befunde und Checkliste (20.12.); Review mit anderem Team (10.01.); Re-Review (17.01.).
5. Debugging-Auftrag 8.1 am bereitgestellten `bug-hunt`-Branch und am eigenen Projekt durchführen. Am 08.12. noch nicht vorliegende Aufgaben/Branches später ergänzen.
6. Endstand testen, JaCoCo/Pipeline/Reports abgleichen, README von einer anderen Person ausprobieren lassen, Collaborator-Zugriff kontrollieren. Beide Links bis 24.01.2027, 23:59 in Teams einreichen.
