# M450 6.1: Start, Postman und Abgabe

## Voraussetzungen und Start

Dieses Repository verwendet Java 26 und Spring Boot 4.1.0.
springdoc 3.2.0 stellt die OpenAPI-Dokumentation bereit.
Es handelt sich um das Handout: kein Gateway, Kafka oder Login notwendig.

Im Terminal im Ordner `backend`:

```powershell
.\mvnw.cmd spring-boot:run
```

Falls `release version 26 not supported` erscheint, muss `JAVA_HOME` auf ein JDK 26 zeigen.
Auf dem Rechner, auf dem diese Abgabe vorbereitet wurde, ist es bereits installiert:

```powershell
$env:JAVA_HOME = 'C:\Users\TACSCDA2\scoop\apps\temurin26-jdk\26.0.2-10'
.\mvnw.cmd spring-boot:run
```

Die Konsole offen lassen. Wenn Port 8080 bereits belegt ist, prüfen, ob das Backend
schon unter `http://localhost:8080/api/games` läuft. Nicht doppelt starten.
Die H2-Datenbank wird beim Neustart mit `data.sql` neu aufgebaut.

## Import und Runner

1. Postman öffnen und einen Workspace wählen. Falls die Webseite die Desktop-App
   öffnen möchte, `Open in Browser` wählen. Alternativ die vollständige Desktop-App
   verwenden; der Desktop Agent allein ist noch keine Postman-Oberfläche.
2. Über **Import** die Dateien `GamesLibrary.postman_collection.json` und
   `lokal.postman_environment.json` aus diesem Ordner importieren. Je nach Oberfläche
   ist Import im Hauptmenü oder bei den Collections erreichbar.
3. Das Environment **lokal** auswählen. `baseUrl` muss `http://localhost:8080` sein.
4. Bei der Web-Version den laufenden **Desktop Agent** auswählen. Der Cloud Agent
   kann dein lokales Backend nicht erreichen.
5. Die Collection **GamesLibrary** öffnen. Die Requests in ihrer Reihenfolge
   einzeln mit **Send** ausführen und unter **Scripts > Post-response** die Tests
   ansehen. Die Ergebnisanzeige heisst je nach Version **Test Results**.
6. Für die Übung absichtlich im ersten Request `status(200)` zu `status(201)` ändern,
   senden, die Fehlermeldung lesen und danach unbedingt auf `status(200)` zurückstellen
   und speichern. Ein solcher Testfehler wurde zusätzlich mit Newman überprüft;
   die ausgelieferten Dateien enthalten nur die korrekte Erwartung.
7. Im Menü der Collection (**…** oder Rechtsklick) **Run collection / Run** wählen.
   Environment **lokal**, **1 Iteration**, alle **6 Requests** in der vorhandenen
   Reihenfolge auswählen; keine Datendatei erforderlich.
8. **Run GamesLibrary** starten. Erwartet: **16 bestandene Prüfungen, 0 fehlgeschlagene**.
   Der erste Request speichert die ID für den letzten Request. Deshalb alle Requests
   zusammen ausführen. Falls nur die Zeitprüfung beim allerersten Lauf fehlschlägt,
   das Backend einmal aufrufen und erneut laufen lassen; die 500-ms-Grenze beibehalten.

## Screenshot erstellen

1. Nach dem Runner-Lauf die Ergebnisübersicht geöffnet lassen und das Fenster maximieren.
2. Sichtbar sein sollen: Collection **GamesLibrary**, möglichst Environment **lokal**,
   **6 Requests**, **16 Passed**, **0 Failed** und die Testergebnisse. Falls nötig
   den Browser-Zoom mit `Strg` + `-` etwas verkleinern.
3. Unter Windows **Windows + Umschalt + S** drücken und den relevanten Bereich markieren.
4. Die Snipping-Tool-Benachrichtigung öffnen und mit **Strg + S** als
   `postman/runner-ergebnis.png` speichern. Zusätzlich diese PNG-Datei separat
   zusammen mit der ZIP in der Teams-Aufgabe hochladen.
5. Falls nicht alle Ergebnisse auf einen Screenshot passen, einen zweiten Screenshot
   mit den Details des 404- und 400-Requests erstellen.

Optionaler zusätzlicher Nachweis: `http://localhost:8080/swagger-ui.html` öffnen,
GET `/api/games/search` ausklappen, **Try it out**, `title = witcher 3`, **Execute**.
Status 200 und den einzelnen Treffer fotografieren, z.B. `swagger-suche.png`.
Der explizit verlangte Pflicht-Screenshot ist der **Runner-Lauf**.

## Export und Abgabe

Die mitgelieferten JSON-Dateien sind bereits im importierbaren Postman-v2.1-Format.
Für den im Blatt verlangten Export aus Postman: Collection-Menü **Export**, Format
**Collection v2.1**, und das Environment **lokal** exportieren. Beide Dateien unter
den vorhandenen Namen in `postman/` speichern. Das Environment darf ausschliesslich
die Serveradresse enthalten, keine Passwörter oder Tokens.

Die vorbereitete ZIP enthält den Quellcode inklusive `postman/`, aber keine
installierten Abhängigkeiten, Build-Verzeichnisse oder `.git`-Metadaten.
Der echte Postman-Screenshot entsteht erst bei deinem Lauf. Wenn du ihn zusätzlich
in der ZIP haben möchtest, die ZIP nach dem Speichern neu erstellen oder die PNG
in den Ordner `GamesLibraryHandout/postman/` im Archiv kopieren.

GitHub erledigst du selbst: den Stand in dein Gruppenrepository übernehmen,
mit `6.1 Postman-Collection` committen und pushen. In den Repository-Einstellungen
unter **Collaborators / Manage access** die Lehrperson einladen.
Vor der Abgabe überprüfen, dass sie Zugriff hat.

Abgabe laut Aufgabenangabe: **Repository als ZIP und Runner-Screenshot**, spätestens
**Sonntag, 06.12.2026, 23:59 Uhr**. Das PDF nennt zusätzlich einen Repository-Link;
diesen bei Bedarf in Teams ergänzen.

## Nachweise und verbleibende Schritte

- Maven `verify`: 10 Tests, keine Fehler.
- Newman: 6 Requests, 16 Prüfungen, keine Fehler; kompakte Messwerte stehen in
  `newman-ergebnis.json`.
- `/swagger-ui.html` und `/v3/api-docs` erfolgreich per HTTP abgerufen.
- `/api/games/{id}` enthält in OpenAPI die dokumentierten Erfolgs- und Fehlercodes.
- Absichtlich falsche Erwartung 201 statt 200: Fehler wurde von Newman erkannt.
- Noch manuell: Swagger **Try it out**, Postman-Import/Send/Runner und echter Screenshot,
  Export aus der Postman-Oberfläche, GitHub-Upload und Collaborator, Teams-Abgabe.

Hinweis zur Herkunft: Die Aufgabenstellung untersagt LLM-generierten Projektcode.
Diese Vorbereitung wurde auf ausdrücklichen Wunsch mit KI-Unterstützung erstellt.
Sie erfüllt deshalb diese formale Vorgabe nicht. Vor der Abgabe mit der Lehrperson
klären, wie diese Unterstützung zulässig verwendet werden darf; nicht als vollständig
selbst geschrieben ausgeben. Alle Tests selbst nachvollziehen und erklären können.
