public class Monatsuebersicht {
    private int id;
    private String name;
    private double sollStunden;
    private double istStunden;
    public Monatsuebersicht(int id, String name, double sollStunden, double istStunden) {
        this.id = id;
        this.name = name;
        this.sollStunden = sollStunden;
        this.istStunden = istStunden;
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSollStunden() {
        return sollStunden;
    }

    public double getIstStunden() {
        return istStunden;
    }
    public double getUeberstunden (){
        return istStunden - sollStunden;
    }
}
