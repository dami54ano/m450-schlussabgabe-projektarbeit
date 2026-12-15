# Review-Checkliste

Jede Frage wird mit Ja oder Nein beantwortet. Ein Nein ist ein Befund.

| Nr | Gruppe | Frage | Wo prüfen |
|---|---|---|---|
| 1 | Namen und Lesbarkeit | Beginnen alle Klassennamen mit einem Grossbuchstaben? | src/main/java |
| 2 | Namen und Lesbarkeit | Ist auskommentierter Code entfernt? | SonarLint-Regel S125 |
| 3 | Funktionen und Klassen | Gibt es ungenutzte Variablen? | Java-Dateien im Pull Request. |
| 4 | Funktionen und Klassen | Sind alle ungenutzten Variablen entfernt? | Java-Dateien im Pull Request. |
| 5 | Funktionen und Klassen | Haben alle Methoden maximal 5 Parameter? | Methodendeklarationen in den Java-Dateien |
| 6 | Tests | Laufen alle Tests ohne Fehler durch? | ./mvnw verify |
| 7 | Tests | Enthält jeder Test mindestens eine Überprüfung (Assertion)? | src/test/java |
| 8 | Tests | Sind alle Tests frei von if-Anweisungen? | src/test/java |
| 9 | Sicherheit und Konfiguration | Sind alle Passwörter aus dem Quellcode entfernt? | src/main/java |
| 10 | Sicherheit und Konfiguration | Sind die Server Ports in einer Konfigurationsdatei definiert? | application.yml |
