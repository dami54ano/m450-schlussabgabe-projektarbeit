# Modul 450 – Schlussabgabe Projektarbeit

[![CI](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit/actions/workflows/ci.yml)

**Arbeitsstand, noch keine vollständige Schlussabgabe.** Abgabe: **24.01.2027, 23:59 Uhr**, Präsentation: **26.01.2027**. Anforderungen und fehlende Nachweise: [Auftragsabgleich](ABGLEICH-SCHLUSSABGABE.md) und [Checkliste](ABGABE-CHECKLISTE.md).

Privates Gruppenrepository: [m450-schlussabgabe-projektarbeit](https://github.com/dami54ano/m450-schlussabgabe-projektarbeit). Teammitglieder und Handout-Fork sind noch zu ergänzen; Lehrperson-Zugriff ist noch einzurichten.

Zusammengestellt am 08.12.2026 für die gemeinsame Abgabe. Enthalten sind die fünf angegebenen Repositories als unveränderte Kopien ihres jeweiligen Standardbranches. Die genauen Commits stehen in [quellen.json](quellen.json).

## Wegweiser

| Thema | Projekt und Dokumentation |
|---|---|
| Teststrategie, Black-Box, Bank-Testprotokoll | [m450-teststrategie](projekte/m450-teststrategie/README.md) |
| Unit-, Integrations-, Security- und E2E-Tests | [Unit-Tests](projekte/Unit-Tests/README.md), [Testreport](projekte/Unit-Tests/TESTREPORT.md) |
| CI-Fallstudie: Linting, Jest und mehrere Jobs | [Dokumentation](projekte/Fallstudie-Test/dokumentation-aufgabe-2-3.md), [persönliche Reflexion](projekte/Fallstudie-Test/reflexion-damiano.md) |
| Frontend-CI, Sharding, Worker und Laufzeitvergleich | [modul-450-ci-testing](projekte/modul-450-ci-testing/README.md), [CI-Dokumentation mit Laufnachweisen](projekte/modul-450-ci-testing/docs/ci-testing.md) |
| TDD, Integrationstest, JaCoCo und Fehlerbericht | [TDD-und-CI-CD-mit-GitHub-Actions](projekte/TDD-und-CI-CD-mit-GitHub-Actions/README.md) |

Der Arbeitsstand unter `backend/`, `frontend/` und `.github/` entspricht dem TDD-Projekt am Commit `d6e889d97f315d73d50d7d2cc97418f9d61acb89`. Sein Code und seine Pipeline wurden unverändert übernommen. Alle fünf Originalprojekte bleiben zusätzlich unter `projekte/` erhalten. Ihre Historien sind über Tags `quellen/<Repositoryname>` erreichbar und im Sammlungsverlauf erhalten. Die unterschiedlichen GamesLibrary-Tests sind noch nicht fachlich zu einer Testsuite zusammengeführt.

## Status der Abgabe

Die fünf Quellstände sind mit dem [Projektauftrag 90.1](unterlagen/90.1_Projektauftrag_Testartefakte_GamesLibrary_5IA23a.pdf) abgeglichen. Es fehlen unter anderem das GamesLibrary-Testkonzept, Controller-Slice-Tests, Postman-Exporte, Reviews und Debugging-Nachweise. Vor der endgültigen Abgabe die [offenen Punkte](ABGABE-CHECKLISTE.md) bearbeiten.

Bestehende Testergebnisse in den Originalberichten sind historische Nachweise. Beim Zusammenstellen wurden die Anwendungstests nicht erneut ausgeführt. Geprüft wurden die Vollständigkeit und die unveränderten Dateiinhalte der übernommenen Projektstände.

## Tests ausführen

Voraussetzungen für den übernommenen Backend-Stand: JDK 26 und Internetzugriff für den mitgelieferten Maven-Wrapper. Der Wrapper lädt Maven 3.9.16, festgelegt in [maven-wrapper.properties](backend/.mvn/wrapper/maven-wrapper.properties); lokal installiertes Maven ist nicht nötig.

PowerShell, aus der Repository-Wurzel:

```powershell
cd backend
$env:SPRING_PROFILES_ACTIVE = 'h2'
.\mvnw.cmd -B clean verify
```

Linux/macOS:

```bash
cd backend
SPRING_PROFILES_ACTIVE=h2 ./mvnw -B clean verify
```

JaCoCo: `backend/target/site/jacoco/index.html`. Testergebnisse: `backend/target/surefire-reports/`. Für diese Backend-Tests ist kein separat laufender Server nötig. Historische Ergebnisse stehen im [Original-README](projekte/TDD-und-CI-CD-mit-GitHub-Actions/README.md); sie sind kein neuer Testnachweis.

**Noch offen:** Postman-Collection und Umgebung fehlen. Die geforderte Zehn-Minuten-Anleitung für alle Tests ist damit noch nicht vollständig. Frontend-/E2E-Anleitungen stehen in den Originalprojekten.

## Weitere Projekte und CI

Setup und Testbefehle stehen in den jeweiligen Projektdokumentationen. Befehle immer im betreffenden Projektordner ausführen. Die Java-Projekte verlangen laut ihren POM-Dateien Java 26. Die Fallstudien-Pipeline verwendet Node 20, die Frontend-CI Node 22.

Der übernommene Workflow unter `.github/workflows/ci.yml` führt das Backend mit `verify` und H2 aus, lädt JaCoCo hoch und hat einen Deploy-Job mit `needs: test` (derzeit nur Echo). Workflows unter `projekte/<Name>/.github/workflows/` bleiben als Originalnachweise erhalten und laufen dort nicht automatisch. Bisherige CI-Läufe liegen in den Original-Repositories; die neue Pipeline prüft den Arbeitsstand an der Wurzel.

## Dateien und Herkunft

- `projekte/`: vollständige exportierte Projektstände, inklusive versteckter Konfigurationsdateien.
- `quellen.json`: Repository-URLs, Branches, Commits und Dateianzahlen.
- `dateien-sha256.json`: SHA-256-Prüfsummen aller übernommenen Projektdateien.
- `ABGABE-CHECKLISTE.md`: fehlende Unterlagen und noch zu prüfende Anforderungen.
- `ABGLEICH-SCHLUSSABGABE.md`: vollständiger Anforderungsabgleich und nächste Schritte.
- `unterlagen/`: Schlussauftrag als PDF.
- `abgabe/Modul-450-Sammlung.zip`: transportierbare Sammlung mit diesen Dokumenten und allen Projektdateien.
- `.quellen/`: lokale Git-Klone mit Historie und ursprüngliche Exportarchive; nicht Teil des Abgabe-ZIPs.

## Hilfsmittel

Die Zusammenstellung, der Auftragsabgleich und diese Übersicht wurden mit Codex erstellt. Vorhandene Projektdateien und Historien wurden übernommen; dabei wurde kein neuer Anwendungs- oder Testcode erstellt. Originalreflexionen und Angaben zum bisherigen KI-Einsatz sind erhalten. Diese Aussage bestätigt nicht die Herkunft sämtlicher älterer Codezeilen.

Der Schlussauftrag erlaubt Sprachmodelle für Reviews und Hinweise mit Offenlegung, verbietet aber LLM-generierten Code und Agentennutzung für Code. Das Team muss den bisherigen Einsatz wahrheitsgemäss ergänzen und Unklarheiten zur Zulässigkeit mit der Lehrperson klären.
