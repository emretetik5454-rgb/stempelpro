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
import java.util.ArrayList;
import javafx.application.Platform;

public class ChefClientGUI extends Application {
    @Override
    public void start(Stage stage) {
        Label titel = new Label("Anwesenheitsübersicht");
        TableView<Mitarbeiter> tabelle = new TableView<>();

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

        Mitarbeiter m1 = new Mitarbeiter(1, "Muhammet");
        Mitarbeiter m2 = new Mitarbeiter(2, "Emre");
        Mitarbeiter m3 = new Mitarbeiter(3, "Jakub");

        m1.setAnwesend(true);
        m2.setAnwesend(false);
        m3.setAnwesend(true);

        tabelle.getItems().add(m1);
        tabelle.getItems().add(m2);
        tabelle.getItems().add(m3);

        int anwesend = 0;
        int abwesend = 0;

        for (Mitarbeiter m : tabelle.getItems()) {
            if (m.isAnwesend()) {
                anwesend ++;
            }else {
                abwesend++;
            }
        }

        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 20px;");
        Label gesamtLabel = new Label("Mitarbeiter gesamt: " + tabelle.getItems().size());
        Label anwesendLabel = new Label("Anwesend: " + anwesend);
        Label abwesendLabel = new Label("Abwesend: " + abwesend);
        layout.getChildren().add(titel);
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

        Scene scene = new Scene(layout,600, 400);
        stage.setTitle("StempelPro - Chef-Client");
        stage.setScene(scene);
        stage.show();
        TCPClient client = new TCPClient("localhost", 54321);
        Thread thread = new Thread(() -> {
            ArrayList<Mitarbeiter> liste = client.verbinden();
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
        });
        thread.setDaemon(true);
        thread.start();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
