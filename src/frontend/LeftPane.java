package frontend;

import backend.MajorScale;
import backend.MinorScale;
import backend.Note;
import backend.Scale;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

import java.util.TreeSet;
import java.util.function.Function;

public class LeftPane extends SidePane {

    private ChoiceBox<Note> tonicBox = new ChoiceBox<>();
    private ChoiceBox<Function<Note, Scale>> scaleBox = new ChoiceBox<>();
    private ChoiceBox<String> nameBox = new ChoiceBox<>();
    private Button generate = new Button("Generate");       // Falta el setOnAction
    private ColorPicker scaleColor = new ColorPicker(Color.YELLOW);
    private static final double LABEL_MARGIN = 40;

    public LeftPane(){
        super();

        tonicBox.getItems().addAll(Note.values());
        scaleBox.getItems().addAll(MajorScale::new, MinorScale::new);
        nameBox.getItems().addAll("Latin", "American");

        StackPane scaleColorWithLabel = createColorPicker("Scale", scaleColor);

        getChildren().addAll(new Label("Tonic"), tonicBox, new Label("Scale"), scaleBox, new Label("Name"), nameBox, generate, new Label("Colors"), scaleColorWithLabel);
    }

    public Note getTonicNote(){
        return tonicBox.getValue();
    }

    public Function<Note, Scale> getScale(){
        return scaleBox.getValue();
    }

    private StackPane createColorPicker(String text, ColorPicker picker) {
        picker.setStyle("-fx-color-label-visible: false;");   // oculta el nombre del color
        picker.setMaxWidth(Double.MAX_VALUE);                 // ocupa la totalidad del ancho

        Label label = new Label(text);
        label.setMouseTransparent(true);                      // el clic pasa al picker

        StackPane pane = new StackPane(picker, label);
        StackPane.setAlignment(label, Pos.CENTER_LEFT);
        StackPane.setMargin(label, new Insets(0, 0, 0, LABEL_MARGIN));
        return pane;
    }
}
