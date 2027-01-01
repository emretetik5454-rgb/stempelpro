import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TableCell;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import java.time.LocalDate;
public class MonatsuebersichtGUI {

    public VBox erstellen() {

        Label titel = new Label("Monatsübersicht");
        titel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        ComboBox<String> monatAuswahl = new ComboBox<>();

        monatAuswahl.getItems().addAll(
                "Jänner", "Februar", "März", "April",
                "Mai", "Juni", "Juli", "August",
                "September", "Oktober", "November", "Dezember"
        );

        ComboBox<Integer> jahrAuswahl = new ComboBox<>();

        int aktuellesJahr = LocalDate.now().getYear();

        for (int i = aktuellesJahr - 5; i <= aktuellesJahr; i++) {
            jahrAuswahl.getItems().add(i);
        }

        monatAuswahl.getSelectionModel().select(LocalDate.now().getMonthValue() - 1);
        jahrAuswahl.setValue(aktuellesJahr);

        HBox auswahl = new HBox(15);

        auswahl.getChildren().add(new Label("Monat:"));
        auswahl.getChildren().add(monatAuswahl);
        auswahl.getChildren().add(new Label("Jahr:"));
        auswahl.getChildren().add(jahrAuswahl);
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

        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 20px;");
        layout.getChildren().add(titel);
        layout.getChildren().add(auswahl);
        layout.getChildren().add(tabelle);
        return layout;
    }
}