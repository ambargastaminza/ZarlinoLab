package frontend;

import javafx.scene.layout.BorderPane;

public class MainPane extends BorderPane {
    public MainPane() {
        setCenter(new KeyboardPane());
        setLeft(new LeftPane());
        setRight(new RightPane());
        setBottom(new BottomPane());
    }
}
