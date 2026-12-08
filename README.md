# Modul 450 – GamesLibrary

[![CI](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/workflows/ci.yml)

Hier sind meine fünf bisherigen Modul-450-Projekte gesammelt. [Bearbeitung und Zugriff](docs/team.md).
**Abgabe: 24.01.2027, 23:59 Uhr · Präsentation: 26.01.2027**

## Was ist wo?

| Ordner / Datei | Inhalt |
|---|---|
| `backend/` | GamesLibrary-Backend mit Java und Tests |
| `frontend/` | GamesLibrary-Weboberfläche mit React |
| `projekte/` | Alle fünf Originalprojekte mit ihren Dokumentationen |
| `.github/workflows/ci.yml` | Automatische Backend-Tests und JaCoCo-Bericht |
| `.github/workflows/frontend.yml` | Frontend-Build und React-Tests in zwei Shards |
| `postman/` | Schnittstellentests mit Collection und lokaler Umgebung |
| `unterlagen/` | Projektauftrag als PDF |
| [Abgabe-Checkliste](ABGABE-CHECKLISTE.md) | Was für die Schlussabgabe noch fehlt |
| [Testkonzept](docs/testkonzept.md) | Strategie, Risiken und Abnahmekriterien |
| [Review](docs/review-checkliste.md) / [Debugging](docs/debugging.md) | Befunde, Korrekturen und Testnachweise |

Handout-Fork: [GamesLibraryHandout – bug-hunt](https://github.com/dami54ano/GamesLibraryHandout/tree/bug-hunt) mit drei behobenen Fehlern und Regressionstests.

Im Arbeitsstand sind die GamesLibrary-Tests aus dem TDD-, Unit-Tests- und CI-Projekt zusammengeführt. Die ursprünglichen Versionen bleiben unter `projekte/` erhalten. Details: [Zusammenführung](docs/test-zusammenfuehrung.md) und [Testbericht](docs/testbericht.md).

## Tests ausführen

Voraussetzung: **JDK 26**. Maven **3.9.16** wird automatisch über den mitgelieferten Wrapper geladen.

`JAVA_HOME` muss auf JDK 26 zeigen. Für das Frontend und Newman wird **Node.js 22 mit npm** benötigt.

Im Projektordner ein PowerShell-Terminal öffnen:

```powershell
cd backend
$env:SPRING_PROFILES_ACTIVE = 'h2'
.\mvnw.cmd -B clean verify
```

Unter Linux/macOS: im Ordner `backend` den Befehl `SPRING_PROFILES_ACTIVE=h2 ./mvnw -B clean verify` verwenden.

Der Test startet seine eigene H2-Datenbank. Den Bericht zur Testabdeckung danach unter `backend/target/site/jacoco/index.html` öffnen.

React-Tests aus der Repository-Wurzel:

```powershell
cd frontend
npm ci
npm test
```

Cypress: Mit laufendem Backend im Ordner `frontend` den Befehl `npm run e2e` ausführen. Das Frontend wird dabei automatisch gestartet; Port 3000 muss frei sein.

Postman: Collection und Umgebung aus `postman/` importieren, Umgebung **lokal** wählen und alle sechs Requests im Runner ausführen. Das Backend muss laufen. [Anleitung und Newman-Befehl](postman/README.md).

Auf GitHub prüft die Pipeline bei Push und Pull Request das Backend und das Frontend. Unter **Actions** liegen die Ergebnisse sowie **jacoco-backend** und **frontend-build**. Deploy wartet auf beide Prüfungen und gibt bisher lediglich eine Meldung aus. Cypress und Postman werden lokal ausgeführt.

## Anwendung starten

Backend in einem PowerShell-Terminal:

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

Frontend in einem zweiten Terminal, ebenfalls vom Projektordner aus (Node.js und npm erforderlich):

```powershell
cd frontend
npm ci
npm start
```

Frontend: http://localhost:3000 · Backend: http://localhost:8080

## Noch offen

Testkonzept, acht Controller-Slice-Tests, technisches Selbstreview und vier Debugging-Einträge sind vorhanden. **Noch nicht abgabefertig:** Ein echtes Peer-/Re-Review fehlt. Ich ergänze meinen vollständigen Namen und lade die Lehrperson selbst ein. Einzelarbeit und KI-Hilfsmittel müssen mit der Lehrperson geklärt werden; weitere offene Nachweise stehen in der Checkliste.

Alle offenen Punkte stehen in der [Checkliste](ABGABE-CHECKLISTE.md), die genauen Anforderungen im [Auftragsabgleich](ABGLEICH-SCHLUSSABGABE.md).

## Hilfsmittel

Codex wurde für Zusammenstellung, Dokumentation, Review und Testausführung eingesetzt. Die neuen Controller-Slice-Tests, der Parameterfehler-Fix sowie die Handout-Regressionstests und -Fixes sind KI-generiert. Auch die Postman-Originaldokumentation nennt KI-generierte Vorbereitung. **Der Projektauftrag verbietet KI-generierten Code**; diese Ergänzungen dürfen nicht als selbst erbrachte Schülerleistung ausgegeben werden. Ihre Verwendung muss mit der Lehrperson geklärt werden. Frühere Hilfsmittelangaben bleiben erhalten.
