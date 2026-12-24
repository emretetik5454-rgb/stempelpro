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

        ChefClient chefClient = new ChefClient();
        chefClient.zeigeAnwesenheit(mitarbeiterListe);


    }
}