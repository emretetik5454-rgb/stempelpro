import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.control.Label;

public class ChefClientGUI extends Application {
    @Override
    public void start(Stage stage) {
        Label titel = new Label("Anwesenheitsübersicht");
        VBox layout = new VBox(10);
        layout.getChildren().add(titel);

        Scene scene = new Scene(layout,600, 400);
        stage.setTitle("StempelPro - Chef-Client");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
