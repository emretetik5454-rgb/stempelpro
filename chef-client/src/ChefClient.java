import java.util.ArrayList;

public class ChefClient {
    public void zeigeAnwesenheit(ArrayList<Mitarbeiter> mitarbeiterListe){
        System.out.println("---Chef-Client---");
        System.out.println("---Anwesenheitübersicht---");

        for (Mitarbeiter m : mitarbeiterListe){
            String status;
            if (m.isAnwesend()) {
                status = "Anwesend";
            }else {
                status = "Abwesend";
            }
            System.out.println(m.getId() + " | " + m.getName() + " | " + status);
        }
    }
}