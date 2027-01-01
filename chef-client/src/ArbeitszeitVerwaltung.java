import java.time.LocalDateTime;
import java.time.Duration;
import java.util.HashMap;

public class ArbeitszeitVerwaltung {

    private final HashMap<Integer, LocalDateTime> einstempelZeiten = new HashMap<>();
    private final HashMap<String, Double> monatsStunden = new HashMap<>();

    public void einstempeln(int id) {

        if (!einstempelZeiten.containsKey(id)) {
            einstempelZeiten.put(id, LocalDateTime.now());
        }
    }

    public double ausstempeln(int id) {

        if (einstempelZeiten.containsKey(id)) {

            LocalDateTime start = einstempelZeiten.get(id);
            LocalDateTime ende = LocalDateTime.now();

            Duration arbeitszeit = Duration.between(start, ende);

            double stunden = arbeitszeit.toSeconds() / 3600.0;

            String schluessel = id + "-" + start.getMonthValue() + "-" + start.getYear();

            if (monatsStunden.containsKey(schluessel)) {
                double bisherigeStunden = monatsStunden.get(schluessel);
                monatsStunden.put(schluessel, bisherigeStunden + stunden);
            } else {
                monatsStunden.put(schluessel, stunden);
            }

            einstempelZeiten.remove(id);

            return stunden;
        }

        return 0;
    }

    public double getMonatsStunden(int id, int monat, int jahr) {

        String schluessel = id + "-" + monat + "-" + jahr;

        if (monatsStunden.containsKey(schluessel)) {
            return monatsStunden.get(schluessel);
        }

        return 0;
    }
}