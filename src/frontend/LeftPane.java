package frontend;

import backend.Note;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;

import java.util.TreeSet;

public class LeftPane extends SidePane {

    private ChoiceBox<Note> tonicBox = new ChoiceBox<>();

    public LeftPane(){
        super();

        tonicBox.getItems().addAll(Note.values());
        getChildren().addAll(new Label("Tonic"), tonicBox);
    }

    public Note getTonicNote(){
        return tonicBox.getValue();
    }
}
