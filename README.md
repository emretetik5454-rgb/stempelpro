# stempelpro
Zeiterfassungssystem mit Stempelterminal, TCP-Server und Chef-Client (JavaFX)

## Chef-Client - Muhammet Eldeniz

### Must-have - Live-Anwesenheitsübersicht

#### Beschreibung

Der Chef-Client ermöglicht dem Chef einen Überblick über die aktuelle Anwesenheit der Mitarbeiter. 

Die Mitarbeiterdaten werden über eine TCP-Verbindung empfangen und automatisch in einer JavaFX-Tabelle angezeigt. 

#### Implementierte Funktionen 

- Anzeige von Mitarbeiternummer, Name und Anwesenheitsstatus
- Automatische Aktualisierung der Mitarbeiterdaten
- Anzeige der Gesamtanzahn der Mitarbeiter
- Anzeige der anwesenden und abwesenden Mitarbeiter
- Vermeidung doppelter Mitarbeitereinträge
- Farbige Anzeige des Verbindungsstatus
- Automatische Wiederverbindung nach fünf Sekunden

#### Klassenstruktur

- `Mitarbeiter.java`  
  Speichert Mitarbeiternummer, Name und Anwesenheitsstatus.

- `ChefClient.java`  
  Berechnet die Anzahl der anwesenden und abwesenden
  Mitarbeiter und gibt diese in der Konsole aus.

- `ChefClientGUI.java`  
  Zeigt die Mitarbeiterdaten und die Anwesenheitsstatistik
  in einer grafischen Benutzeroberfläche an.

- `TCPClient.java`  
  Stellt die Verbindung zum Server her und verarbeitet
  die empfangenen Mitarbeiterdaten.

- `Main.java`  
  Dient zum Testen der konsolenbasierten
  Anwesenheitsübersicht.

#### TCP-Kommunikation

Die Kommunikation zwischen dem Chef-Client und dem
Server erfolgt über eine TCP-Verbindung mithilfe
der Java-Klasse Socket.

Die Mitarbeiterdaten werden zeilenweise empfangen
und anschließend verarbeitet.

Beispiel für das aktuelle Testformat:

    1;Muhammet;true
    2;Emre;false
    3;Jakub;true

Die einzelnen Werte werden durch ein Semikolon getrennt.

- Erster Wert: Mitarbeiternummer
- Zweiter Wert: Mitarbeitername
- Dritter Wert: Anwesenheitsstatus

Dabei bedeutet true anwesend und false abwesend.

Die Netzwerkkommunikation läuft in einem separaten
Thread, damit die Benutzeroberfläche während des
Datenempfangs weiterhin bedienbar bleibt.

Bei einem Verbindungsabbruch versucht der Chef-Client
nach fünf Sekunden automatisch, die Verbindung
erneut herzustellen.

#### Programmstart

Für die Ausführung des Chef-Clients werden ein
Java Development Kit (JDK) und JavaFX benötigt.

1. Projekt in IntelliJ IDEA öffnen.
2. JavaFX-Bibliothek einbinden.
3. JavaFX-Modulpfad in den VM-Optionen einstellen.
4. Die Klasse `ChefClientGUI.java` starten.

Für lokale Funktionstests kann unter macOS
ein Testserver über das Terminal gestartet werden:

```bash
nc -l 54321
```

Anschließend können Mitarbeiterdaten beispielsweise
in folgendem Format eingegeben werden:

```text
1;Muhammet;true
2;Emre;false
3;Jakub;true
```

Die empfangenen Mitarbeiterdaten werden automatisch
in der grafischen Benutzeroberfläche angezeigt.

Aktuelle Testkonfiguration:

- Serveradresse: localhost
- Port: 54321

#### Durchgeführte Funktionstests

Die Funktionen des Chef-Clients wurden mit einem
lokalen TCP-Testserver überprüft.

Folgende Tests wurden erfolgreich durchgeführt:

- Programmstart ohne laufenden Server
- Erfolgreicher Verbindungsaufbau zum Testserver
- Empfang mehrerer Mitarbeiterdaten
- Anzeige der Mitarbeiter in der Tabelle
- Automatische Aktualisierung des Anwesenheitsstatus
- Überprüfung der Mitarbeiteranzahl
- Vermeidung doppelter Mitarbeitereinträge
- Erkennung eines Verbindungsabbruchs
- Automatische Wiederverbindung nach fünf Sekunden
- Farbänderung des Verbindungsstatus

#### Aktueller Entwicklungsstand

Die grundlegenden Funktionen der Live-Anwesenheitsübersicht
wurden implementiert und mit einem lokalen TCP-Testserver
erfolgreich getestet.

#### Konfigurationsdatei

Die Serveradresse und die Portnummer werden aus der Datei
`chef-client/config.properties` eingelesen.

Beispiel:

    serverIP=localhost
    port=54321

Dadurch können die Verbindungseinstellungen geändert werden,
ohne den Java-Code anzupassen.

Nach einer Änderung muss der Chef-Client neu gestartet werden.
Das Arbeitsverzeichnis ist der Projektordner `stempelpro`.

#### Fehlerbehandlung

Folgende Fehler werden erkannt und behandelt:

- Fehlende Konfigurationsdatei
- Ungültige Portnummer
- Fehlende Serveradresse
- Fehlgeschlagene Serververbindung
- Ungültige Mitarbeiter-ID
- Fehlender Mitarbeitername
- Ungültiger Anwesenheitsstatus
- Fehlerhaftes Nachrichtenformat

Ungültige Mitarbeiterdaten werden übersprungen.
Bei einem Verbindungsabbruch versucht der Chef-Client
nach fünf Sekunden erneut, eine Verbindung herzustellen.