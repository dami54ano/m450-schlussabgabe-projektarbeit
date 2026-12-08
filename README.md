# Modul 450 – GamesLibrary

[![CI](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/workflows/ci.yml)

Meine fünf bisherigen Modul-450-Projekte sind hier gesammelt. Die GamesLibrary-Tests sind zusammengeführt; die Originale bleiben unter `projekte/` erhalten.

**Abgabe: 24.01.2027, 23:59 Uhr · Präsentation: 26.01.2027**

## Was ist wo?

| Ort | Inhalt |
|---|---|
| `backend/`, `frontend/` | Anwendung und automatisierte Tests |
| `postman/` | Collection und Umgebung |
| `projekte/` | Originalprojekte |
| `docs/` | Testkonzept, Berichte und Review-Unterlagen |
| [Checkliste](ABGABE-CHECKLISTE.md) | Stand und nächste Aufgaben |

[Handout-Fork](https://github.com/dami54ano/GamesLibraryHandout/tree/bug-hunt). Einzelbearbeitung; die Lehrperson lade ich selbst ein.

## Tests ausführen

Voraussetzungen: **JDK 26**, **Node.js 22 mit npm**. Maven **3.9.16** lädt der Wrapper automatisch. `JAVA_HOME` muss auf JDK 26 zeigen; dessen `bin` muss im PATH stehen. Prüfen: `java -version`, `node --version`, `npm --version`. Erste Downloads benötigen Internet und zusätzliche Zeit.

Alle Terminals beginnen im Repository-Hauptordner. Unter Windows PowerShell die Befehle wie angegeben verwenden; unter Linux/macOS `./mvnw` statt `./mvnw.cmd`.

**1. Backend-Tests** (eigene H2-Testdatenbank, kein Server nötig):

```powershell
cd backend
./mvnw.cmd -B clean verify
```

JaCoCo: `backend/target/site/jacoco/index.html`. Mockito 5 und JUnit 6: [Begründung zur Version](docs/versionshinweise.md).

**2. Backend für Postman und Cypress starten**, in einem eigenen Terminal:

```powershell
cd backend
./mvnw.cmd spring-boot:run
```

Warten, bis der Server auf **http://localhost:8080** bereit ist. Eine neue Instanz enthält die Beispieldaten. Beenden mit `Ctrl+C`.

**3. Postman**, in einem weiteren Terminal, vor Cypress:

Zuerst `http://localhost:8080/api/games` einmal im Browser öffnen und auf die Antwort warten. Das wärmt den Server für die vorhandene 500-ms-Prüfung auf; diese misst damit keinen Kaltstart. Alternativ in PowerShell: `Invoke-RestMethod http://localhost:8080/api/games | Out-Null`.

```powershell
npx --yes newman@6.2.1 run postman/GamesLibrary.postman_collection.json -e postman/lokal.postman_environment.json
```

Alternativ beide JSON-Dateien in Postman importieren, Umgebung **lokal** wählen und Collection ausführen. Die vorhandene 500-ms-Prüfung kann bei Kaltstart oder hoher Last fehlschlagen; [Details](postman/README.md).

**4. React und Cypress**, bei weiterhin laufendem Backend:

```powershell
cd frontend
npm ci
npm run test:ci
npm run e2e
```

Cypress startet das Frontend; **Port 3000 muss frei sein**. Falls die Entwicklungsumgebung `ELECTRON_RUN_AS_NODE` setzt, vorher in PowerShell `Remove-Item Env:ELECTRON_RUN_AS_NODE -ErrorAction SilentlyContinue` ausführen. Cypress verändert Testdaten; vor einem erneuten Lauf das Backend neu starten.

## Anwendung und Pipeline

Manuelle Bedienung bei laufendem Backend: im Ordner `frontend` nach `npm ci` den Befehl `npm start` ausführen. Oberfläche: **http://localhost:3000**.

GitHub Actions prüft Backend und Frontend bei Push und Pull Request. Unter **Actions → Lauf → Artifacts** liegen `jacoco-backend`, `frontend-build` und nach erfolgreichen Prüfungen `gameslibrary-backend`. Letzteres enthält das startbare JAR: entpacken und mit `java -jar backend-0.0.1-SNAPSHOT.jar` starten. Deploy wartet mit `needs` auf beide Testbereiche. Postman und Cypress laufen lokal.

## Stand und Hilfsmittel

**6.2 Controller-Test und Testbericht bearbeiten wir später.** Vorhandene Dateien sind Vorarbeit. Danach folgt 7.1; 7.2 und höhere Aufträge sind noch nicht als eigene Aufgaben abgeschlossen. Technische Vorarbeiten zu 8.1 bleiben erhalten.

Codex wurde für Zusammenführung, Dokumentation, Review, Konfiguration und Testausführung genutzt. Neue Controller-Slice-Tests, Parameterfehler-Fix sowie Handout-Regressionstests und -Fixes sind KI-generiert. Auch die Postman-Vorbereitung nennt KI-Unterstützung. **Der Auftrag verbietet KI-generierten Code.** Diese Arbeiten sind keine selbst erbrachte Schülerleistung; die zulässige weitere Verwendung muss mit der Lehrperson geklärt werden.
