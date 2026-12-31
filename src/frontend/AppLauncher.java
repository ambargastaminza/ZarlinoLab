package frontend;

import backend.Note;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppLauncher extends Application {
    public void main(){
        launch();
    }

    @Override
    public void start(Stage stage){
        stage.setTitle("ZarlinoLab");

        Scene scene = new Scene(new MainPane(), 800, 600);
        stage.setScene(scene);

        stage.show();
    }
}
