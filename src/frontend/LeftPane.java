package frontend;

import backend.MajorScale;
import backend.MinorScale;
import backend.Note;
import backend.Scale;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;

import java.util.TreeSet;
import java.util.function.Function;

public class LeftPane extends SidePane {

    private ChoiceBox<Note> tonicBox = new ChoiceBox<>();
    private ChoiceBox<Function<Note, Scale>> scaleBox = new ChoiceBox<>();
    private ChoiceBox<String> nameBox = new ChoiceBox<>();
    private Button generate = new Button("Generate");
    private ColorPicker scaleColor = new ColorPicker();

    public LeftPane(){
        super();

        tonicBox.getItems().addAll(Note.values());
        scaleBox.getItems().addAll(MajorScale::new, MinorScale::new);
        nameBox.getItems().addAll("Latin", "American");

        getChildren().addAll(new Label("Tonic"), tonicBox, new Label("Scale"), scaleBox, new Label("Name"), nameBox, generate, new Label("Colors"));
    }

    public Note getTonicNote(){
        return tonicBox.getValue();
    }

    public Function<Note, Scale> getScale(){
        return scaleBox.getValue();
    }
}
