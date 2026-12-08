# Testkonzept GamesLibrary

Stand: 08.12.2026. Dieses Konzept wird vor den neuen Controller- und Regressionstests versioniert. Bestehende Testergebnisse: [Testbericht](testbericht.md).

## 1. Testobjekt, Strategie und Risiken

Testobjekt ist die GamesLibrary im Repository-Hauptverzeichnis: REST-CRUD und Suche, Validierung und Fehlerantworten, Speicherung in H2 sowie React-Oberfläche. Archivierte Fremdprojekte sind Herkunftsnachweise. Die Steam-Schnittstelle wird nicht durch lokale CRUD-Tests abgedeckt.

Bewertung: Eintrittswahrscheinlichkeit und Auswirkung jeweils 1 (gering) bis 3 (hoch); Priorität ist das Produkt.

| Risiko | Eintritt | Auswirkung | Priorität | Massnahme / Teststufe |
|---|---:|---:|---:|---|
| Ungültige Anfragen werden gespeichert oder liefern HTTP 500 | 3 | 3 | 9 | Controller-Slice: ungültiger Body, fehlender Suchparameter, nicht numerische ID; Integration mit H2 |
| Update oder Löschen verändert das falsche Spiel | 2 | 3 | 6 | Mockito-Service-Tests mit Argumentprüfung; CRUD-Integration |
| Suche liefert falsche Treffer oder scheitert bei leerer Liste | 2 | 2 | 4 | Unit-, Integrations- und Postman-Tests mit Treffer und ohne Treffer |
| UI-Änderung verhindert Bedienung | 2 | 2 | 4 | React-Tests, Cypress; manueller Usability-Test als ergänzende Prüfung |
| Externe Steam-API ist nicht erreichbar | 2 | 2 | 4 | Externe Tests separat; kein Fremddienst für lokale CRUD-Abnahme erforderlich. Steam-Verhalten bleibt eine Abdeckungslücke |

## 2. Rollen

Der alleinige Bearbeiter `dami54ano` verantwortet Planung, Durchführung, Fehlerbehebung und Abgabe; siehe [Teamangaben](team.md). Ein unabhängiges Team muss das Peer-Review und Re-Review übernehmen. Die Lehrperson beurteilt die Abgabe. Einzelarbeit und KI-Hilfsmittel müssen entsprechend den Auftragsregeln geklärt werden.

## 3. Infrastruktur und Testdaten

JDK 26, Maven-Wrapper 3.9.16, Spring Boot 4.1.0, JUnit/Mockito, MockMvc und JaCoCo; Node.js 22, npm, React Testing Library, Cypress und Newman. Versionen aus POM/Lockfile sind verbindlich. H2-Profil für Backend-Tests; isolierte Mock-Service-Instanz pro Controller-Slice, keine Datenbank im Slice. Integrationstests verwenden Testdaten/Fixtures und räumen schreibende Szenarien auf. Kein Produktivsystem verwenden.

Feste Vergangenheit für gültige Release-Daten; relative Zukunft für Validierungsfehler. GameBadges-Grenzen werden mit fester Clock geprüft. Postman/Cypress laufen gegen lokale Ports 8080/3000 und können Daten verändern. Vor diesen Läufen eine frische H2-Instanz starten. Keine Secrets in Collection, Berichten oder Git.

## 4. Vorgehen

Neue Defekte: zuerst Erwartung und Reproduktion dokumentieren, Regressionstest schreiben und den beobachteten roten Lauf festhalten; Test vor Fix committen, danach minimale Korrektur und grünen Gesamtlauf committen. Historische rote Versuche werden nicht nachträglich als echter TDD-Zyklus ausgegeben. KI-erzeugte Ergänzungen werden offengelegt und sind keine eigenständig erbrachte Schülerleistung.

GitHub Actions führt Backend und Frontend aus. Deploy darf nur nach erfolgreichen Tests starten; JaCoCo und Frontend-Build werden als Artefakte gespeichert. Postman und Cypress werden derzeit lokal ausgeführt.

## 5. Testableitung

| Eingabe / Regel | Äquivalenzklassen und Grenzen | Erwartung |
|---|---|---|
| Titel beim Erstellen | Text / leer / nur Leerzeichen | 201 bei gültigem Spiel; sonst 400, kein Service-Aufruf |
| Datum | Vergangenheit / heute / morgen / fehlt | Vergangenheit und heute zulässig; Zukunft/fehlend 400 |
| ID | vorhanden / unbekannt / nicht numerisch | 200 / 404 / 400 |
| Suchparameter | vorhanden mit Treffer / ohne Treffer / fehlt | Liste / leere Liste / 400 |
| Neu-Badge | Alter -1, 0, 30, 31 Tage | falsch, wahr, wahr, falsch; feste Clock |

Entscheidungstabelle für POST:

| Titel gültig | Datum gültig | JSON lesbar | Ergebnis | Service aufgerufen |
|---|---|---|---|---|
| ja | ja | ja | 201 | ja |
| nein | beliebig | ja | 400 | nein |
| ja | nein | ja | 400 | nein |
| beliebig | beliebig | nein | 400 | nein |

Mockito isoliert Service-Abhängigkeiten; `verify` prüft relevante Aufrufe und `verifyNoInteractions` die frühe Ablehnung. MockMvc prüft Status, JSON-Inhalt und Controller-Vertrag. JaCoCo zeigt nicht getestete Zeilen/Zweige; eine hohe Quote allein beweist keine korrekte Fachlogik.

## 6. Durchführung und Abnahme

Reihenfolge: Unit-Tests → Controller-Slices → H2-Integration → React-Build/Tests → lokales Postman/Cypress → manuelles Review/Usability. Befehle stehen im README. Gesamtergebnis mit Commit, Datum, Umgebung, Fehlern und Abdeckung im Testbericht dokumentieren.

Technische Kriterien: alle ausgeführten Tests grün, keine übersprungenen Tests; mindestens 10 Unit-Tests mit mindestens 3 Mock-Verifikationen; mindestens 3 echte WebMvc-Slice-Fälle; mindestens 5 Postman-Prüfungen; keine offenen kritischen Defekte; CI auf dem finalen main-Commit grün und JaCoCo-Artefakt vorhanden. Ausgangsabdeckung: 67,42 % Zeilen; kein willkürliches 100-%-Ziel. Änderungen müssen die betroffenen Fehlerpfade prüfen und Abdeckungsänderungen erklären.

Formale Abnahme zusätzlich: echtes Peer-/Re-Review, vier nachvollziehbare Debugging-Einträge, eigene Handout-Fork-Arbeit, bestätigter Lehrerzugriff und geklärte Hilfsmittel. Ein technischer grüner Lauf reicht dafür nicht aus.

## 7. Fehlerbehandlung

Fehler über `.github/ISSUE_TEMPLATE/bug.md` erfassen: Commit/Umgebung, minimale Schritte, Soll/Ist, Schweregrad, Regressionstest. Hoch: Datenverlust oder Kernfunktion blockiert; mittel: falsches Ergebnis/HTTP-Verhalten mit Umgehung; niedrig: Darstellung/Dokumentation ohne Funktionsverlust. Hoch vor Abgabe beheben; verbleibende mittlere/niedrige Fehler im Bericht mit Begründung aufführen. Fix erst nach passendem Regressionstest und Gesamtlauf schliessen; Review-Befunde mit stabiler Nummer im Commit referenzieren.
