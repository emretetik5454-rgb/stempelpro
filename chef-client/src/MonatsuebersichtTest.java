import java.time.LocalDate;
public class MonatsuebersichtTest {
    public static void main(String[] args) throws InterruptedException {

        Monatsuebersicht m1 = new Monatsuebersicht(1, "Muhammet", 160, 170);
        Monatsuebersicht m2 = new Monatsuebersicht(2, "Emre", 160, 155);
        Monatsuebersicht m3 = new Monatsuebersicht(3, "Jakub", 160, 160);

        System.out.println("--- Überstundenberechnung ---");
        System.out.println(m1.getName() + ": " + m1.getUeberstunden());
        System.out.println(m2.getName() + ": " + m2.getUeberstunden());
        System.out.println(m3.getName() + ": " + m3.getUeberstunden());
        System.out.println("--- Arbeitszeitberechnung ---");

        ArbeitszeitVerwaltung verwaltung = new ArbeitszeitVerwaltung();

        int monat = LocalDate.now().getMonthValue();
        int jahr = LocalDate.now().getYear();

        verwaltung.einstempeln(1);
        Thread.sleep(10000);
        double arbeitszeit1 = verwaltung.ausstempeln(1);
        System.out.println("Erste Arbeitszeit in Sekunden: " + arbeitszeit1 * 3600);
        verwaltung.einstempeln(1);
        Thread.sleep(5000);
        double arbeitszeit2 = verwaltung.ausstempeln(1);
        System.out.println("Zweite Arbeitszeit in Sekunden: " + arbeitszeit2 * 3600);
        double gesamt = verwaltung.getMonatsStunden(1, monat, jahr);

        System.out.println("Gesamtzeit in Sekunden: " + gesamt * 3600);
        System.out.println("Gesamtzeit in Stunden: " + gesamt);
    }
}