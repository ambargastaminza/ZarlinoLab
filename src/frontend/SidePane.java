package frontend;

import javafx.geometry.Insets;
import javafx.scene.layout.VBox;

public abstract class SidePane extends VBox {
    private static final int WIDTH = 160;
    private static final int SPACING = 10;
    private static final int PADDING = 10;

    public SidePane(){
        super(SPACING);
        setPrefWidth(WIDTH);
        setPadding(new Insets(PADDING));
    }
}
