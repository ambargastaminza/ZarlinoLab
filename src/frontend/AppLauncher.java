package frontend;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class AppLauncher extends Application {
    public void main(){
        launch();
    }

    @Override
    public void start(Stage stage){
        stage.setTitle("ZarlinoLab");

        VBox vbox = new VBox();
        Scene scene = new Scene(vbox, 800, 600);
        stage.setScene(scene);
        stage.show();
    }
}
