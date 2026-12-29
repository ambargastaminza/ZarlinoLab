package frontend;

import javafx.scene.layout.BorderPane;

public class MainPane extends BorderPane {
    public MainPane() {
        setCenter(new KeyboardPane());
        // más adelante: setLeft(...), setRight(...), setBottom(...)
    }
}
