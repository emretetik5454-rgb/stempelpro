import java.io.IOException;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class TCPClient {
    private String serverIP;
    private int port;

    public TCPClient(String serverIP, int port) {
        this.serverIP = serverIP;
        this.port = port;
    }
    public ArrayList<Mitarbeiter> verbinden() {
        ArrayList<Mitarbeiter> mitarbeiterListe = new ArrayList<>();
        try (Socket socket = new Socket(serverIP, port)) {
            System.out.println("Verbindung erfolgreich");
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String nachricht;
            while ((nachricht = reader.readLine()) != null) {
                System.out.println(nachricht);
                String[] teile = nachricht.split(";");
                int id = Integer.parseInt(teile[0]);
                String name = teile[1];
                boolean anwesend = Boolean.parseBoolean(teile[2]);
                Mitarbeiter m = new Mitarbeiter(id, name);
                m.setAnwesend(anwesend);
                mitarbeiterListe.add(m);
                System.out.println(m.getId());
                System.out.println(m.getName());
                System.out.println(m.isAnwesend());
            }
        } catch (IOException e) {
            System.out.println("Verbindung fehlgeschlagen");
            System.out.println(e.getMessage());
        }
        return mitarbeiterListe;
    }
    public static void main(String[] args) {
        TCPClient client = new TCPClient("localhost", 54321);
        ArrayList<Mitarbeiter> liste = client.verbinden();
        System.out.println("Mitarbeiter gesamt: " + liste.size());
    }
}
