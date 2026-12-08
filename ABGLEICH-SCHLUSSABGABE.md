# Abgleich mit Projektauftrag 90.1

Stand: 08.12.2026. Grundlage: Projektauftrag unter `unterlagen/`, Seiten 3–5 und 7–8. Dieser Abgleich beschreibt den aktuellen Stand; historische Messungen behalten ihre Commit-Zuordnung unter `docs/nachweise/`.

| Bereich | Vorgabe | Aktueller Stand |
|---|---|---|
| Testkonzept | Sieben Elemente, mindestens drei bewertete Risiken, messbare Kriterien; vor Teständerungen nachführen | Vorhanden; vor den neuen Slices committed. Bei weiteren Änderungen nachführen. |
| Unit-Tests | Mindestens zehn; drei mit Mockito/verify; positive, negative und Grenzfälle; TDD | Vorhandene Suite und echter Red-/Green-Verlauf dokumentiert. KI-generierte Ergänzungen erfüllen nicht die Eigenleistungsregel. |
| Integration/Postman | SpringBootTest mit H2, Collection und Umgebung, mindestens fünf Prüfungen, keine Fremddienste | Vorhanden und ausgeführt. Postman hat eine lastabhängige 500-ms-Prüfung. |
| 6.2 | WebMvcTest/MockMvc/MockitoBean; mindestens drei Fälle; einseitiger Bericht mit Empfehlung | Acht Slices und Bericht als Vorarbeit vorhanden; Aufgabe wird später bearbeitet. |
| Pipeline | Build/Test bei Push, grün auf main, roter Lauf, JaCoCo-Artefakt, Deploy mit needs | Vorhanden; Deploy stellt nun das zuvor geprüfte JAR bereit. Kein Hosting erforderlich. |
| 7.1 | Fünf behobene Clean-Code-Befunde und Checkliste | Technisches KI-Selbstreview vorhanden; Auswahl noch kein abgeschlossener Clean-Code-Auftrag. |
| 7.2/7.3 | Anderes Team reviewen; erhaltene Befunde umsetzen und Re-Review | Spätere Aufgaben; derzeit nur Vorlage, keine behauptete Durchführung. |
| 8.1 | Drei Handout-Defekte im Fork und ein eigener Defekt, jeweils Regressionstest und Protokoll | Technische Vorarbeit vorhanden, KI-generiert; spätere eigene Bearbeitung und Hilfsmittelklärung erforderlich. |
| Qualität/Prozess | README erlaubt Teststart in zehn Minuten, nachvollziehbare Beiträge, kein LLM-Code | Anleitung aktualisiert; Erstdownloads separat berücksichtigen. KI-Code widerspricht weiterhin der Vorgabe. |
| Präsentation | Vier Minuten plus Frage, Strategie/Pipeline/Kennzahl erklären | Später vorzubereiten. |

## Abweichungen und offene Entscheidungen

- Einzelbearbeitung laut Nutzer; Auftrag sieht Zweier-/Dreierteam vor. Lehrperson wird vom Nutzer eingeladen, verlangt ist Zugriff bereits während der Bearbeitung.
- Auftrag nennt JUnit 5, vorhandenes Spring Boot 4 benötigt für Spring-Tests JUnit 6. [Versionsbegründung](docs/versionshinweise.md).
- Offenlegung von KI-Code ersetzt keine Erlaubnis. Bestehende Herkunftshinweise bleiben erhalten.
- Frühere Aufgaben gehören zum Projekt. Ob alle ursprünglichen Abgaben aus 3.1/3.2/5.1 und Teststrategie enthalten sind, muss noch abgeglichen werden.
- Screenshot als Präsentations-Plan-B, ZIP, Prüfsummen und Sharding sind Zusatzhilfen. Keine pauschale Pflicht zu einem separaten Usability- oder Reflexionsdokument aus diesem Schlussauftrag ableiten.

Abgabe: privates Repository auf main und Link zum Handout-Fork/bug-hunt bis **24.01.2027, 23:59 Uhr**. Präsentation **26.01.2027**. Aktuelle Aufgaben: [Checkliste](ABGABE-CHECKLISTE.md).
