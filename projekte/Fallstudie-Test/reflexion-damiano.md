# Reflexion CI/CD-Pipeline

## Meine Entscheidungen

Ich habe mich entschieden die Linting und die Tests in eigene Jobs auf zuteilen. Linting prüft den code mit ESLint. Die Tests führt doe Jest-Tests für denn Header.

Ich habe es auf github gepusht jedoch zum simulieren habe ich das Deployment mit Echo gemacht.

## Was ich verstanden habe

Ich hab verstanden das die github actions auf einem eigenem Runner laufen. Deswegen müssen die dependencies einzeln selbst vorhanden sein.
Linting und Tests können gleichzeitig laufen weil sie nichts mit einander zu tuhn haben.

## Einsatz der KI bei Aufgabe 2 und 3

Bei Aufgabe 2 habe ich die KI für Beispiele zur Jest- und ESLint-Konfiguration
sowie zur Fehleranalyse verwendet.

Bei Aufgabe 3 habe ich die KI hauptsächlich zum Entwickeln von Ideen für die
Aufteilung in mehrere Jobs verwendet.

## Aufgetretene Fehler

Beim ersten versuch hatte ich probleme mit dem Paket: @testing-library/dom
Da ich es noch nicht installiert hatte.
Dazu hatte ich ein Echo problem beim Yaml file da ich es falsch geschrieben habe.

## Was ich bei einer nächsten Pipeline verbessern würde

Bei der nächsten Pipeline würde ich ein richtigen Deploy machen und die packages die gebraucht werden davor berreits installieren somit spare ich mir zeit.
