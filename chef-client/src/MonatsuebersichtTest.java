public class MonatsuebersichtTest {
    public static void main(String[] args) {

        Monatsuebersicht m1 = new Monatsuebersicht(1, "Muhammet", 160, 170);
        Monatsuebersicht m2 = new Monatsuebersicht(2, "Emre", 160, 155);
        Monatsuebersicht m3 = new Monatsuebersicht(3, "Jakub", 160, 160);

        System.out.println(m1.getName() + ": " + m1.getUeberstunden());
        System.out.println(m2.getName() + ": " + m2.getUeberstunden());
        System.out.println(m3.getName() + ": " + m3.getUeberstunden());
    }
}