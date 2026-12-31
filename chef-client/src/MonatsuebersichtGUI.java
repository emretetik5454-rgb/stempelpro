import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MonatsuebersichtGUI {

    public VBox erstellen() {

        Label titel = new Label("Monatsübersicht");
        titel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 20px;");
        layout.getChildren().add(titel);

        return layout;
    }
}