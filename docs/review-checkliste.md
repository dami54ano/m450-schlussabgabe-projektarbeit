# Technisches Selbstreview

Stand: 08.12.2026. Reviewer: **Codex (KI)**. Dies ist kein Review durch ein anderes Schülerteam. Die drei bereits bei der Zusammenführung behobenen Punkte werden rückblickend geprüft, nicht als damaliges Peer-Review ausgegeben.

| Nr. | Ort / Befund | Prinzip | Schwere | Korrektur | Technische Nachprüfung |
|---|---|---|---|---|---|
| 1 | `GlobalExceptionHandler`: fehlender Suchparameter ergibt 500 | Klare Fehlerverträge | mittel | Spezifischen Parameterfehler mit 400 behandeln; `d042129` | `missingSearchParameter_returns400WithoutCallingService`: vorher rot, danach grün |
| 2 | `GlobalExceptionHandler`: nicht numerische ID ergibt 500 | Eingaben früh ablehnen | mittel | Typfehler mit 400 behandeln; `d042129` | `nonNumericId_returns400WithoutCallingService`: vorher rot, danach grün; Service bleibt unberührt |
| 3 | Ursprüngliche Maven-Konfiguration übersieht `*IT`-Klassen | Verlässliche, explizite Testausführung | hoch | Surefire-Includes für Test/Tests/IT; `abab327` | Aktueller Report enthält GameControllerIT (7) und GameSecurityIT (5) |
| 4 | Ursprünglicher allgemeiner Handler behandelt kaputtes JSON als 500 | Spezifische Fehlerbehandlung | mittel | Bestehenden JSON-Handler aus Unit-Projekt übernommen; `abab327` | `malformedJsonReturnsBadRequestInsteadOfServerError` ist grün |
| 5 | Ursprüngliches GameForm-Modal ohne Dialogrolle/Beschriftung | Verständliche und zugängliche Oberfläche | mittel | Vorhandene `role`, `aria-modal`, `aria-labelledby` und Schliessen-Beschriftung aus CI-Projekt übernommen; `abab327` | Attribute im Code geprüft; 27 Cypress-Tests im Zusammenführungslauf grün. Kein vollständiger manueller Accessibility-Test |

Die Punkte 1–2 wurden in diesem Durchgang gefunden und korrigiert; 3–5 sind dokumentierte Übernahme-Korrekturen. Sie sind nicht automatisch fünf akzeptierte Clean-Code-Befunde nach dem Bewertungsraster. Ob diese Auswahl dafür genügt, muss das unabhängige Review beurteilen.

## Checkliste für das unabhängige Review

- Verständliche Namen und kleine Methoden; keine unnötigen Duplikate.
- Controller delegieren Geschäftslogik; Service und Repository klar getrennt.
- Validierung und HTTP-Fehlerverträge stimmen überein.
- Tests prüfen beobachtbares Verhalten, räumen Daten auf und sind unabhängig.
- Keine Secrets; Hilfsmittel und Übernahmen nachvollziehbar.
- Jeden Befund mit Ort, Prinzip, Schweregrad und konkretem Vorschlag erfassen.
- Nach einer Korrektur Commit und erneuten Prüfschritt dokumentieren.

Vorlage für das noch ausstehende Peer-Review: [Review-Protokoll](review/peer-review.md).
