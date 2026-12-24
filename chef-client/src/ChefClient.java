import java.util.ArrayList;

public class ChefClient {
    public void zeigeAnwesenheit(ArrayList<Mitarbeiter> mitarbeiterListe){
        int anwesend = 0;
        int abwesend = 0;

        System.out.println("---Chef-Client---");
        System.out.println("---Anwesenheitübersicht---");

        for (Mitarbeiter m : mitarbeiterListe){
            String status;
            if (m.isAnwesend()) {
                status = "Anwesend";
                anwesend++;
            }else {
                status = "Abwesend";
                abwesend++;
            }
            System.out.println(m.getId() + " | " + m.getName() + " | " + status);
        }

        System.out.println("--------------------------");
        System.out.println("Mitarbeiter geasmt: " + mitarbeiterListe.size());
        System.out.println("Anwesend: " + anwesend);
        System.out.println("Abwesend: " + abwesend);
    }
}