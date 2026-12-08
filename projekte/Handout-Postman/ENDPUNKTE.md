# GamesLibrary: Endpunkte

Das Handout verwendet ein einzelnes Backend auf `http://localhost:8080`.
Das Postman-Environment `lokal` enthält ausschliesslich `baseUrl`.

| Methode | Pfad | Zweck | Antworten |
|---|---|---|---|
| GET | `/api/games` | Alle Spiele auflisten | 200, JSON-Array |
| GET | `/api/games/{id}` | Einzelnes Spiel lesen | 200; 404 bei unbekannter ID |
| GET | `/api/games/search?title=...` | Teilwortsuche, Gross-/Kleinschreibung egal | 200, auch bei leerer Trefferliste |
| POST | `/api/games` | Spiel erstellen | 201; 400 bei Validierungsfehlern |
| PUT | `/api/games/{id}` | Spiel aktualisieren | 200; 400; 404 |
| DELETE | `/api/games/{id}` | Spiel löschen | 204 ohne Body; 404 |
| GET | `/api/steam/search?term=...` | Steam-Suche über externen Dienst | 200; 500 bei externem Fehler |
| GET | `/api/steam/game/{appId}` | Steam-Details über externen Dienst | 200; 500 bei externem Fehler |

## OpenAPI und Swagger UI

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- Export der generierten Beschreibung: `openapi.json`
- Für `/api/games/{id}` dokumentiert GET die Antworten 200 und 404,
  PUT 200/400/404 und DELETE 204/404.
- `title` ist obligatorisch und darf nicht leer sein. `releaseDate` muss
  vorhanden sein und darf nicht in der Zukunft liegen.
- Ungültige Eingaben liefern `status: 400` und Feldmeldungen in `details`.

## Erklärung der Testfälle

Die Suche ohne Treffer ist ein negativer Suchfall, aber kein HTTP-Fehler:
Die Suchressource existiert und verarbeitet die Anfrage erfolgreich (200, `[]`).
Bei einer unbekannten ID fehlt dagegen die konkret angeforderte Ressource (404).
Der ungültige POST verletzt den Eingabevertrag (400). Beide HTTP-Fehlerfälle
werden ausdrücklich getestet; eine leere Trefferliste ersetzt keinen dieser Tests.

`baseUrl` trennt die Serveradresse von den Requests. So kann dieselbe Collection
gegen einen anderen Server laufen, ohne jeden Request einzeln zu ändern.
Der Export im Repository macht Tests versionierbar, teilbar und reproduzierbar.
Eine Schema-Prüfung prüft Pflichtfelder und Datentypen unabhängig von konkreten
Werten; ein Wertvergleich kontrolliert dagegen beispielsweise den gefundenen Titel.
OpenAPI beschreibt Methoden, Pfade, Parameter, Eingabe-/Ausgabeformate und Statuscodes,
die ein Aufrufer ohne Einblick in den Quellcode benötigt.

Das Genre-Beispiel im Aufgabenblatt prüft Status und einen Teil des Inhalts.
Eine vollständige Schema-Prüfung, Antwortzeit und Fehlerfälle fehlen dort.

## Optional: Einbindung in die CI-Pipeline

Nach `mvn verify` das gebaute Backend mit Java 26 starten, auf einen erfolgreichen
GET `/api/games` warten und anschliessend vom Repository-Stamm aus ausführen:

```sh
npx --yes newman@6.2.1 run postman/GamesLibrary.postman_collection.json -e postman/lokal.postman_environment.json
```

Ein fehlgeschlagener Test erzeugt einen Exitcode ungleich null und lässt den
Pipeline-Schritt scheitern. Den Backend-Prozess danach auch bei Fehlern beenden.
Die Collection speichert die erste ID als Collection-Variable `gameId` und verwendet
sie im sechsten Request für die Schema-Prüfung.
