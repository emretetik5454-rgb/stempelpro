import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TableCell;
public class MonatsuebersichtGUI {

    public VBox erstellen() {

        Label titel = new Label("Monatsübersicht");
        titel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        TableView<Monatsuebersicht> tabelle = new TableView<>();

        TableColumn<Monatsuebersicht, Integer> idSpalte = new TableColumn<>("ID");
        TableColumn<Monatsuebersicht, String> nameSpalte = new TableColumn<>("Name");
        TableColumn<Monatsuebersicht, Double> sollSpalte = new TableColumn<>("Sollstunden");
        TableColumn<Monatsuebersicht, Double> istSpalte = new TableColumn<>("Iststunden");
        TableColumn<Monatsuebersicht, Double> ueberstundenSpalte = new TableColumn<>("Überstunden");

        idSpalte.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameSpalte.setCellValueFactory(new PropertyValueFactory<>("name"));
        sollSpalte.setCellValueFactory(new PropertyValueFactory<>("sollStunden"));
        istSpalte.setCellValueFactory(new PropertyValueFactory<>("istStunden"));
        ueberstundenSpalte.setCellValueFactory(new PropertyValueFactory<>("ueberstunden"));
        ueberstundenSpalte.setCellFactory(spalte -> new TableCell<Monatsuebersicht, Double>() {
            @Override
            protected void updateItem(Double stunden, boolean leer) {
                super.updateItem(stunden, leer);

                if (leer || stunden == null) {
                    setText(null);
                    setStyle("");
                } else if (stunden > 0) {
                    setText("+" + stunden);
                    setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                } else if (stunden < 0) {
                    setText(stunden.toString());
                    setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                } else {
                    setText("0.0");
                    setStyle("-fx-text-fill: black;");
                }
            }
        });
        tabelle.getColumns().add(idSpalte);
        tabelle.getColumns().add(nameSpalte);
        tabelle.getColumns().add(sollSpalte);
        tabelle.getColumns().add(istSpalte);
        tabelle.getColumns().add(ueberstundenSpalte);
        idSpalte.setPrefWidth(60);
        nameSpalte.setPrefWidth(180);
        sollSpalte.setPrefWidth(140);
        istSpalte.setPrefWidth(140);
        ueberstundenSpalte.setPrefWidth(140);

        tabelle.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        tabelle.setPlaceholder(new Label("Keine Monatsdaten vorhanden"));

        tabelle.setStyle("-fx-font-size: 14px;");
        Monatsuebersicht m1 = new Monatsuebersicht(1, "Muhammet", 160, 170);
        Monatsuebersicht m2 = new Monatsuebersicht(2, "Emre", 160, 155);
        Monatsuebersicht m3 = new Monatsuebersicht(3, "Jakub", 160, 160);

        tabelle.getItems().add(m1);
        tabelle.getItems().add(m2);
        tabelle.getItems().add(m3);

        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 20px;");
        layout.getChildren().add(titel);
        layout.getChildren().add(tabelle);

        return layout;
    }
}