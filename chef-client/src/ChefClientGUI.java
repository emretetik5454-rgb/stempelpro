import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.control.Label;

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

        Mitarbeiter m1 = new Mitarbeiter(1, "Muhammet");
        Mitarbeiter m2 = new Mitarbeiter(2, "Emre");
        Mitarbeiter m3 = new Mitarbeiter(3, "Jakub");

        m1.setAnwesend(true);
        m2.setAnwesend(false);
        m3.setAnwesend(true);

        tabelle.getItems().add(m1);
        tabelle.getItems().add(m2);
        tabelle.getItems().add(m3);

        VBox layout = new VBox(10);
        layout.getChildren().add(titel);
        layout.getChildren().add(tabelle);

        Scene scene = new Scene(layout,600, 400);
        stage.setTitle("StempelPro - Chef-Client");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
