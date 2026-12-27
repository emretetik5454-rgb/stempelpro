import java.io.IOException;
import java.net.Socket;

public class TCPClient {
    private String serverIP;
    private int port;

    public TCPClient(String serverIP, int port) {
        this.serverIP = serverIP;
        this.port = port;
    }
    public void verbinden() {
        try (Socket socket = new Socket(serverIP, port)) {
            System.out.println("Verbindung erfolgreich");
        } catch (IOException e) {
            System.out.println("Verbindung fehlgeschlagen");
            System.out.println(e.getMessage());
        }
    }
    public static void main(String[] args) {
        TCPClient client = new TCPClient("localhost", 5000);
        client.verbinden();
    }
}
