public class Mitarbeiter {
    private int id;
    private String name;
    private boolean anwesend;

    public Mitarbeiter(int id, String name) {
        this(id, name, false);
    }

    public Mitarbeiter(int id, String name, boolean anwesend) {
        this.id = id;
        this.name = name;
        this.anwesend = anwesend;
    }
    public int getId() {
        return id;
    }
    public String getName(){
        return name;
    }
    public boolean isAnwesend(){
        return anwesend;
    }

    public void setId (int id){
        this.id=id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAnwesend(boolean anwesend) {
        this.anwesend = anwesend;
    }

}
