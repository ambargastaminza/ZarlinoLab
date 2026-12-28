package frontend;

import backend.Note;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import static backend.Note.NOTES_COUNT;

public class KeyboardPane extends Canvas {

    public final Note[] whiteNotes = {Note.C, Note.D, Note.E, Note.F, Note.G, Note.A, Note.B};

    public final Note[] blackNotes = {Note.C_SHARP, Note.D_SHARP, Note.F_SHARP, Note.G_SHARP, Note.A_SHARP};

    public void redrawCanvas(Canvas canvas){
        double widthWhite = canvas.getWidth()/14;
        double heightWhite = canvas.getHeight();
        double widthBlack = widthWhite * 0.6;
        double heightBlack = heightWhite * 0.6;
        GraphicsContext gc = getGraphicsContext2D();

        for(int i = 0; i < whiteNotes.length; i++){
            gc.setFill(keyColorForWhites(i));
            gc.fillRect(i * widthWhite, 0, widthWhite, heightWhite);
            gc.setStroke(Color.BLACK);
            gc.strokeRect(i * widthWhite, 0, widthWhite, heightWhite);
        }

        for(int i = 0; i < whiteNotes.length; i++){
            if(i % whiteNotes.length != Note.E.ordinal() && i % whiteNotes.length != Note.B.ordinal()){
                double x = (i + 1) * widthWhite - widthBlack / 2;
                gc.setFill(keyColorForBlacks(i));
                gc.fillRect(x, 0, widthBlack, heightBlack);
            }
        }
    }

    private Color keyColor(int key, Color color, Note[] notesArray){
        if(getScale().containsNote(notesArray[key % NOTES_COUNT])){     // Falta agregar el método getScale() que permite obtener la escala que selecciona el usuario.
            return Color.YELLOW;
        }
        return color;
    }

    private Color keyColorForWhites(int key){
        return keyColor(key, Color.WHITE, whiteNotes);
    }

    private Color keyColorForBlacks(int key){
        return keyColor(key, Color.BLACK, blackNotes);
    }


}