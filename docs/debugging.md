# Debugging-Protokoll – Auftrag 8.1

Durchgeführt am 08.12.2026 durch **Codex (KI)** auf Wunsch des Bearbeiters. Tests und Fixes sind KI-generiert, keine eigenständig erbrachte Schülerleistung. Die formale Zulässigkeit ist gemäss Hilfsmittelregel ungeklärt. Die folgenden Ergebnisse wurden tatsächlich ausgeführt; sie ersetzen keine persönliche Erklärung oder Reflexion.

Umgebung: Windows, Temurin JDK 26.0.2, Maven-Wrapper 3.9.16, Spring Boot 4.1.0 und H2. Methode: Codevergleich mit dem Handout-Hauptbranch, reproduzierbare Regressionstests, roter Commit vor Fix, anschliessend vollständiger Maven-Lauf. Es wird keine nicht durchgeführte Breakpoint-Debuggersitzung behauptet.

## Handout-Fork: drei Defekte

Fork: [dami54ano/GamesLibraryHandout, Branch bug-hunt](https://github.com/dami54ano/GamesLibraryHandout/tree/bug-hunt). Ausgangspunkt: `14de3afa0af5694481a8bc610e19e2d84d11038d` des Handouts.

Gemeinsamer [roter Test-Commit 88ec723](https://github.com/dami54ano/GamesLibraryHandout/commit/88ec723) mit drei fehlgeschlagenen Tests; [Fix-Commit 58a12d0](https://github.com/dami54ano/GamesLibraryHandout/commit/58a12d0) mit drei grünen Regressionstests. Nachweise: [rot](nachweise/bug-hunt-red.txt), [grün](nachweise/bug-hunt-green.txt). Gesamtlauf `mvnw.cmd -B clean verify`: vier Tests inklusive Kontexttest, keine Fehler oder übersprungenen Tests. Die Tests rollen ihre Daten per Transaktion zurück.

### D1 – Löschen entfernt kein Spiel

- Ort: `backend/src/main/java/ch/diethelm/backend/service/GameService.java`, `deleteGame`.
- Reproduktion: Spiel speichern, ID an `deleteGame` übergeben, danach `existsById` prüfen.
- Soll/Ist: Datensatz soll verschwinden; vorher bleibt er trotz erfolgreicher Existenzprüfung vorhanden.
- Ursache: Der Aufruf `gameRepository.deleteById(id)` fehlt.
- Fix: Nach der Existenzprüfung tatsächlich löschen. Nicht vorhandene IDs behalten die bisherige Fehlerbehandlung.
- Regression: `BugHuntRegressionTest.delete_removesExistingGame`; vor Fix `expected false but was true`, nach Fix grün. Schwere: hoch (Kernfunktion ohne Wirkung).

### D2 – Suche beachtet unerwartet Gross-/Kleinschreibung

- Ort: `GameRepository.findByTitleContaining` und `GameService.searchByTitle`.
- Reproduktion: `UniqueBuGHuntTitle` speichern und nach `uniquebughunttitle` suchen.
- Soll/Ist: Genau das gespeicherte Spiel soll gefunden werden; vorher null Treffer.
- Ursache: Abgeleitete JPA-Methode enthält kein `IgnoreCase`, obwohl der dokumentierte Vertrag dies verlangt.
- Fix: Repository-Methode, Javadoc und Service-Aufruf auf `findByTitleContainingIgnoreCase` umstellen.
- Regression: `BugHuntRegressionTest.search_ignoresCase`, prüft Anzahl und konkrete ID. Vorher rot, danach grün. Schwere: mittel.

### D3 – Heutiges Erscheinungsdatum wird abgelehnt

- Ort: `model/Game.java`, Constraint auf `releaseDate`.
- Reproduktion: Vollständiges Game mit `LocalDate.now()` durch Jakarta Validator prüfen.
- Soll/Ist: Heute ist erlaubt; vorher entsteht eine Constraint-Verletzung.
- Ursache: `@Past` schliesst heute aus; Regel und Fehlermeldung verbieten nur die Zukunft.
- Fix: `@PastOrPresent` verwenden.
- Regression: `BugHuntRegressionTest.releaseDate_acceptsTodayButRejectsTomorrow` prüft heute und morgen. Vorher scheitert heute, danach sind beide Erwartungen erfüllt. Schwere: mittel. Datumsgrenze verwendet die lokale Systemzeitzone; Lauf nicht über Mitternacht erfolgt.

## D4 – Eigener Fehler: ungültige Anfrageparameter liefern 500

- Repository: [Schlussabgabe](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit).
- Ort: `backend/src/main/java/ch/diethelm/backend/config/GlobalExceptionHandler.java`.
- Reproduktion: MockMvc-GET auf `/api/games/search` ohne `title` oder auf `/api/games/abc`.
- Soll/Ist: HTTP 400 für fehlerhafte Eingaben; vorher HTTP 500 in beiden Fällen.
- Ursache: `MissingServletRequestParameterException` und `MethodArgumentTypeMismatchException` fallen in den allgemeinen Exception-Handler.
- Fix: Gemeinsamer spezifischer Handler liefert eine strukturierte 400-Antwort, ohne interne Details preiszugeben.
- Regressionen: `GameControllerSliceTest.missingSearchParameter_returns400WithoutCallingService` und `nonNumericId_returns400WithoutCallingService`. Beide prüfen Status, JSON-Status und dass der Service nicht aufgerufen wird. Schwere: mittel.
- [Roter Commit ff35f58](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/commit/ff35f58), [Fix d042129](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/commit/d042129). [Roter CI-Lauf](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/runs/48077983843): Backend fehlgeschlagen, Deploy übersprungen.
- Lokaler Nachweis: [acht Slice-Tests, zwei Fehler vor Fix](nachweise/controller-slice-red.txt), [acht grün nach Fix](nachweise/controller-slice-green.txt). Vollständiger Backend-Lauf nach Fix: **54 Tests, keine Fehler, keine übersprungenen Tests**.

## Erkenntnisse

Ein erfolgreicher HTTP-Aufruf beweist keine Zustandsänderung: D1 prüft daher den gespeicherten Zustand. Abgeleitete Repository-Namen ändern das Suchverhalten: D2 prüft echte H2-Abfragen. Datumsgrenzen müssen explizit geprüft werden: D3 testet heute und morgen. Ein allgemeiner Fehlerhandler kann Eingabefehler verdecken: D4 isoliert die Web-Schicht mit Mock-Service. Diese technischen Schlussfolgerungen stammen aus dem KI-gestützten Durchgang; eine persönliche Reflexion des Bearbeiters steht aus.
