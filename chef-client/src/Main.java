import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Mitarbeiter> mitarbeiterListe = new ArrayList<>();

        Mitarbeiter m1 = new Mitarbeiter(1, "Muhammet");
        Mitarbeiter m2 = new Mitarbeiter(2, "Emre");
        Mitarbeiter m3 = new Mitarbeiter(3, "Jakub");

        m1.setAnwesend(true);
        m2.setAnwesend(false);
        m3.setAnwesend(true);

        mitarbeiterListe.add(m1);
        mitarbeiterListe.add(m2);
        mitarbeiterListe.add(m3);

        System.out.println("---Chef-Client---");
        System.out.println("---Anwesenheitsübersicht---");

        for (Mitarbeiter m : mitarbeiterListe) {
            String status;

            if (m.isAnwesend()) {
                status = "Anwesend";
            } else {
                status = "Abwesend";
            }

            System.out.println(m.getId() + " | " +
                    m.getName() + " | " + status);
        }
    }
}