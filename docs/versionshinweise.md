# JUnit-Version

Prüfung am 08.12.2026: Das vorhandene Handout verwendet Spring Boot 4.1.0. Der Test-Classpath enthält JUnit Jupiter 6.0.3 und Mockito 5.23.0. Der Auftrag nennt dagegen JUnit 5.

Spring Framework verlangt seit Version 7 für die SpringExtension JUnit Jupiter 6 oder höher: [offizielle Dokumentation](https://docs.spring.io/spring/reference/7.0/testing/testcontext-framework/support-classes.html). Davon hängen SpringBootTest und WebMvcTest ab.

Ein blosses Überschreiben auf JUnit 5 ist nicht kompatibel. Dafür wären ein Wechsel auf eine ältere Spring-Boot-/Spring-Version und Anpassungen der Starter und Testimports erforderlich. Der vorgegebene Anwendungsstack bleibt unverändert; die Abweichung ist mit der Lehrperson zu klären.

Die Versionswahl ändert nichts an der KI-Herkunft des Codes. Offenlegung ist keine Ausnahmegenehmigung für das Verbot im Auftrag.
