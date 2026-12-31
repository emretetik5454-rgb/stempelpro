import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.application.Platform;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class ChefClientGUI extends Application {
    @Override
    public void start(Stage stage) {
        Label titel = new Label("Anwesenheitsübersicht");
        TableView<Mitarbeiter> tabelle = new TableView<>();
        tabelle.setPlaceholder(new Label("Keine Mitarbeiterdaten vorhanden"));
        TableColumn<Mitarbeiter, Integer> idSpalte = new TableColumn<>("ID");
        TableColumn<Mitarbeiter, String> nameSpalte = new TableColumn<>("Name");
        TableColumn<Mitarbeiter, String> statusSpalte = new TableColumn<>("Status");
        idSpalte.setCellValueFactory(
                new PropertyValueFactory<>("id"));
        nameSpalte.setCellValueFactory(
                new PropertyValueFactory<>("name"));
        statusSpalte.setCellValueFactory(data -> {
            if (data.getValue().isAnwesend()) {
                return new SimpleStringProperty("Anwesend");
            } else {
                return new SimpleStringProperty("Abwesend");
            }
        });
        tabelle.getColumns().add(idSpalte);
        tabelle.getColumns().add(nameSpalte);
        tabelle.getColumns().add(statusSpalte);

        idSpalte.setPrefWidth(80);
        nameSpalte.setPrefWidth(300);
        statusSpalte.setPrefWidth(300);
        tabelle.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);


        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 20px;");
        Label gesamtLabel = new Label("Mitarbeiter gesamt: 0");
        Label anwesendLabel = new Label("Anwesend: 0");
        Label abwesendLabel = new Label("Abwesend: 0");
        Label verbindungsLabel = new Label("Verbindungsaufbau ...");
        verbindungsLabel.setStyle("-fx-text-fill: orange; -fx-font-size: 14px;");
        layout.getChildren().add(titel);
        layout.getChildren().add(verbindungsLabel);
        HBox statistik = new HBox(20);
        statistik.getChildren().add(gesamtLabel);
        statistik.getChildren().add(anwesendLabel);
        statistik.getChildren().add(abwesendLabel);
        layout.getChildren().add(statistik);
        layout.getChildren().add(tabelle);
        titel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        gesamtLabel.setStyle("-fx-font-size: 16px;");
        anwesendLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: green;");
        abwesendLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: red;");

        TabPane tabPane = new TabPane();
        Tab anwesenheitTab = new Tab("Anwesenheitsübersicht");
        anwesenheitTab.setContent(layout);
        anwesenheitTab.setClosable(false);

        MonatsuebersichtGUI monatsGUI = new MonatsuebersichtGUI();

        Tab monatsTab = new Tab("Monatsübersicht");
        monatsTab.setContent(monatsGUI.erstellen());
        monatsTab.setClosable(false);

        tabPane.getTabs().add(anwesenheitTab);
        tabPane.getTabs().add(monatsTab);

        Scene scene = new Scene(tabPane, 700, 450);
        stage.setTitle("StempelPro - Chef-Client");
        stage.setScene(scene);
        stage.show();
        Properties properties = new Properties();

        try (FileInputStream datei = new FileInputStream("chef-client/config.properties")) {
            properties.load(datei);
        } catch (IOException e) {
            verbindungsLabel.setText("Konfigurationsdatei konnte nicht geladen werden");
            System.out.println(e.getMessage());
            return;
        }

        String serverIP = properties.getProperty("serverIP", "").trim();
        int port;

        try {
            port = Integer.parseInt(properties.getProperty("port", "").trim());
        } catch (NumberFormatException e) {
            verbindungsLabel.setText("Ungültige Portnummer");
            return;
        }

        if (serverIP.isEmpty() || port < 1 || port > 65535) {
            verbindungsLabel.setText("Ungültige Serverkonfiguration");
            return;
        }

        TCPClient client = new TCPClient(serverIP, port);
        Thread thread = new Thread(() -> {
            while (true) {
                client.verbinden(liste -> {
                    Platform.runLater(() -> {
                        tabelle.getItems().clear();
                        tabelle.getItems().addAll(liste);
                        int anwesendNeu = 0;
                        int abwesendNeu = 0;

                        for (Mitarbeiter m : liste) {
                            if (m.isAnwesend()) {
                                anwesendNeu++;
                            } else {
                                abwesendNeu++;
                            }
                        }
                        gesamtLabel.setText("Mitarbeiter gesamt: " + liste.size());
                        anwesendLabel.setText("Anwesend: " + anwesendNeu);
                        abwesendLabel.setText("Abwesend: " + abwesendNeu);
                    });
                }, status -> {
                    Platform.runLater(() -> {
                        verbindungsLabel.setText(status);
                        if (status.equals("Server verbunden")) {
                            verbindungsLabel.setStyle("-fx-text-fill: green; -fx-font-size: 14px;");
                        } else {
                            verbindungsLabel.setStyle("-fx-text-fill: red; -fx-font-size: 14px;");
                        }
                    });
                });
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        thread.setDaemon(true);
        thread.start();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
