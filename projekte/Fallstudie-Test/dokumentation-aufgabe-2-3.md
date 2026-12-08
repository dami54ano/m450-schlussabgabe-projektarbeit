# Dokumentation CI/CD-Pipeline

## Aufgabe 2: Tests und Linting

Die bestehende Pipeline wurde für automatische Qualitätsprüfungen erweitert.
Die vorherige Pipeline wurde als `ci-1.yml-done` archiviert. Danach wurde die
Pipeline `ci-2.yml` erstellt und später als `ci-2.yml-done` archiviert.

Die Pipeline führt folgende Schritte aus:

1. Repository auschecken
2. Node.js 20 einrichten
3. Dependencies installieren
4. ESLint mit `npm run lint` ausführen
5. Jest mit `npm test -- --ci` ausführen

Für die Tests wurden nur fehlende Pakete ergänzt: Jest, JSDOM, React Testing
Library und `@testing-library/dom`. Die vorhandenen React-, Next.js- und
ESLint-Versionen wurden beibehalten.

Für die Komponente `Header` wurden Tests erstellt. Sie prüfen den App-Namen
und die tatsächlich vorhandenen Links `/`, `/register`, `/join` und `/list`.
Wenn ESLint oder Jest fehlschlägt, wird die Pipeline beendet. Es wird kein
`continue-on-error` verwendet.

### KI-Rolle

Die KI wurde für Beispiele zur Jest- und ESLint-Konfiguration, für
Fehleranalyse und zur Kontrolle der YAML-Struktur verwendet.

### Eigene Entscheidungen

Ich habe selbst geprüft, welche Pakete bereits installiert waren. Ich habe
entschieden, die bestehenden Versionen nicht unnötig zu ändern und nur die
fehlenden Testpakete zu installieren. Bei den Header-Tests habe ich selbst
kontrolliert, dass keine erfundenen Links getestet werden.

## Aufgabe 3: Multiple Jobs

Für Aufgabe 3 wurde die Pipeline in `ci-3.yml` aufgeteilt. Sie besteht aus
den drei Jobs `lint`, `test` und `deploy`.

Mögliche Varianten wären ein einziger Job mit allen Schritten, getrennte Jobs
für Linting und Tests oder zusätzliche Jobs für Build, Veröffentlichung und
Deployment. Ich habe die einfache Variante mit den drei Jobs gewählt, weil sie
die Anforderungen erfüllt und leicht verständlich bleibt.

Die Jobs `lint` und `test` können parallel laufen, weil sie unabhängig
voneinander sind. Da jeder Job auf einem eigenen Runner läuft, enthält jeder
Job seinen eigenen Checkout, die Node.js-Einrichtung und die Installation der
Dependencies.

Der Deploy-Job verwendet:

```yaml
needs: [lint, test]
```

Dadurch startet der Deploy-Job erst, wenn sowohl Linting als auch Tests
erfolgreich abgeschlossen wurden. Ein echtes Deployment war nicht nötig und
wurde deshalb mit folgender Ausgabe simuliert:

```text
Deployment successful
```

### KI-Rolle

Die KI wurde hauptsächlich zum Entwickeln von Ideen für die Aufteilung in
mehrere Jobs verwendet. Zusätzlich wurde sie zur Kontrolle von `needs` und
zur Analyse eines YAML-Fehlers verwendet.

### Eigene Entscheidungen

Ich habe mich für drei übersichtliche Jobs entschieden, weil diese Variante
leicht zu erklären ist. Linting und Tests laufen parallel. Das Deployment ist
mit `needs` von beiden Jobs abhängig, damit kein fehlerhafter Stand simuliert
bereitgestellt wird.

## Geänderte Dateien

- `.github/workflows/ci-1.yml-done`: archivierter ursprünglicher Workflow
- `.github/workflows/ci-2.yml-done`: archivierte Pipeline mit Linting und Tests
- `.github/workflows/ci-3.yml`: aktive Pipeline mit mehreren Jobs
- `package.json`: Testscript und Testabhängigkeiten
- `package-lock.json`: aufgelöste Paketversionen
- `jest.config.js`: Jest-Konfiguration
- `jest.setup.js`: Einrichtung von Testing Library
- `src/app/components/Header.test.js`: Jest-Tests für den Header
- `dokumentation-aufgabe-2-3.md`: diese Dokumentation

## Prüfung

Die Jest-Tests, ESLint und der Next.js-Build wurden lokal erfolgreich
ausgeführt. Die YAML-Syntax der Workflows wurde ebenfalls geprüft.
