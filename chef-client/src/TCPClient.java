import java.io.IOException;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.function.Consumer;

public class TCPClient {
    private String serverIP;
    private int port;

    public TCPClient(String serverIP, int port) {
        this.serverIP = serverIP;
        this.port = port;
    }
    public ArrayList<Mitarbeiter> verbinden(Consumer<ArrayList<Mitarbeiter>>aktualisierung, Consumer<String> verbindungsstatus) {
        ArrayList<Mitarbeiter> mitarbeiterListe = new ArrayList<>();
        try (Socket socket = new Socket(serverIP, port)) {
            System.out.println("Verbindung erfolgreich");
            verbindungsstatus.accept("Server verbunden");
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String nachricht;
            while ((nachricht = reader.readLine()) != null) {
                String[] teile = nachricht.split(";", -1);
                if (teile.length != 3) {
                    System.out.println("Ungültige Servernachricht");
                    continue;
                }
                int id;
                try {
                    id = Integer.parseInt(teile[0].trim());
                } catch (NumberFormatException e) {
                    System.out.println("Ungültige Mitarbeiter-ID");
                    continue;
                }
                String name = teile[1].trim();

                if (name.isEmpty()) {
                    System.out.println("Mitarbeitername fehlt");
                    continue;
                }
                String status = teile[2].trim();
                if (!status.equalsIgnoreCase("true") &&
                        !status.equalsIgnoreCase("false")) {
                    System.out.println("Ungültiger Anwesenheitsstatus");
                    continue;
                }
                boolean anwesend = Boolean.parseBoolean(status);
                Mitarbeiter m = new Mitarbeiter(id, name, anwesend);
                for (int i = 0; i < mitarbeiterListe.size(); i++) {
                    if (mitarbeiterListe.get(i).getId() == m.getId()) {
                        mitarbeiterListe.remove(i);
                        break;
                    }
                }
                mitarbeiterListe.add(m);
                aktualisierung.accept(new ArrayList<>(mitarbeiterListe));
            }
        } catch (IOException e) {
            System.out.println("Verbindung fehlgeschlagen");
            System.out.println(e.getMessage());
        }finally {
            verbindungsstatus.accept("Server nicht verbunden");
        }
        return mitarbeiterListe;
    }
    public static void main(String[] args) {
        TCPClient client = new TCPClient("localhost", 54321);
        ArrayList<Mitarbeiter> liste = client.verbinden(daten -> {
            System.out.println("Mitarbeiter gesamt: " + daten.size());
        }, status -> {
            System.out.println(status);
        });
        System.out.println("Mitarbeiter gesamt: " + liste.size());
    }
}
