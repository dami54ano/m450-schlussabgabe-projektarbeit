# Zusammenführung vorhandener Tests

Stand: 08.12.2026. Die Originalstände unter `projekte/` bleiben unverändert.

| Übernahme | Herkunft | Anpassung |
|---|---|---|
| GameControllerIT, GameSecurityIT | Unit-Tests, Commit `bcf88b9` | Zusätzliche Integrations- und Security-Tests |
| GameServiceMockitoTest | GameServiceTest aus Unit-Tests | Nur Klassenname geändert; bestehender TDD-GameServiceTest bleibt erhalten |
| Surefire-Konfiguration | Unit-Tests/pom.xml | Auch Klassen mit Suffix `IT` werden ausgeführt |
| GlobalExceptionHandler | Unit-Tests | Vorhandene Korrektur für ungültiges JSON (400 statt 500) übernommen |
| App-, GameCard- und SearchBar-Tests | modul-450-ci-testing, Commit `a17f3cd` | Veralteten CRA-Beispieltest durch vorhandenen GamesLibrary-Test ersetzt |
| GameForm | modul-450-ci-testing | Bereits vorhandene Dialog- und Accessibility-Angaben übernommen |
| Cypress 00-smoke und 07-eigene-tests | Unit-Tests | Vorhandene sechs E2E-Dateien bleiben erhalten |
| Frontend-Skripte, Lockfile und Node-Version | modul-450-ci-testing | Build-Prüfung, Sharding und Worker-Modus übernommen |
| Frontend-Pipeline | modul-450-ci-testing | Als wiederverwendbarer Workflow eingebunden; Deploy wartet nun auf Backend und Frontend |
| Postman-Collection und Umgebung | Lokaler Ordner GamesLibraryHandout/postman | Unverändert übernommen; ursprüngliche Dokumentation unter projekte/Handout-Postman archiviert |

GameBadges, TitleNormalizer und GameApiIntegrationTest aus dem TDD-Projekt bleiben erhalten. Die beiden GameService-Testklassen überschneiden sich in den Szenarien; ihre Testanzahlen sind keine Anzahl unterschiedlicher Anforderungen. Die Variante aus Unit-Tests prüft unter anderem zusätzlich die Repository-Aufrufe beim Lesen und die vom Repository zurückgegebene ID beim Erstellen.

Die Header-Tests der Fallstudie gehören zu einer anderen Next.js-Anwendung. Sie bleiben bei `projekte/Fallstudie-Test` und werden nicht in die GamesLibrary-Tests importiert. Die Bank-/Autovermietungsaufgaben enthalten dokumentierte manuelle Tests und bleiben ebenfalls separat.

## Grenzen

Die Zusammenführung ersetzt weder die fehlenden Controller-Slice-Tests noch den TDD-Prozess, Team-Reviews oder den Debugging-Auftrag am Handout-Fork. Testdurchläufe und ihre Resultate werden separat im Testbericht festgehalten. Historische Zahlen der Originalprojekte gelten nicht automatisch für diesen Stand.

## Hilfsmittel

Die vorhandenen Dateien wurden mit Codex verglichen, übernommen und geprüft. Die Maven- und Workflow-Konfiguration sowie ein Klassenname wurden für die gemeinsame Ausführung angepasst. Es wurden dabei keine neuen Testfälle erfunden. Herkunftshinweise der Originalarbeiten, insbesondere die ausdrückliche KI-Angabe der Postman-Arbeit, bleiben erhalten. Die Einhaltung der Hilfsmittelregel muss vor der benoteten Abgabe geklärt werden.
