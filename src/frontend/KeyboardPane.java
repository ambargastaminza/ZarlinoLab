package frontend;

import backend.Note;
import backend.Scale;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import static backend.Note.NOTES_COUNT;

public class KeyboardPane extends Canvas {

    private static final Note[] WHITE_NOTES = {Note.C, Note.D, Note.E, Note.F, Note.G, Note.A, Note.B};

    private static final int ORDINAL_OF_E = 2;

    private static final int ORDINAL_OF_B = 6;

    private static final Note[] BLACK_NOTES = {Note.C_SHARP, Note.D_SHARP, Note.F_SHARP, Note.G_SHARP, Note.A_SHARP};

    private static final int WIDTH = 700;

    private static final int HEIGHT = 200;

    private Scale scale;

    public KeyboardPane(){
        super(WIDTH, HEIGHT);
        redraw();
    }

    public void setScale(Scale scale){
        this.scale = scale;
        redraw();
    }

    public void redraw(){
        double widthWhite = getWidth()/14;
        double heightWhite = getHeight();
        double widthBlack = widthWhite * 0.6;
        double heightBlack = heightWhite * 0.6;
        GraphicsContext gc = getGraphicsContext2D();

        for(int i = 0; i < WHITE_NOTES.length; i++){
            gc.setFill(keyColorForWhites(i));
            gc.fillRect(i * widthWhite, 0, widthWhite, heightWhite);
            gc.setStroke(Color.BLACK);
            gc.strokeRect(i * widthWhite, 0, widthWhite, heightWhite);
        }

        for(int i = 0; i < WHITE_NOTES.length; i++){
            if((i % WHITE_NOTES.length) != ORDINAL_OF_E && (i % WHITE_NOTES.length) != ORDINAL_OF_B){
                double x = (i + 1) * widthWhite - widthBlack / 2;
                gc.setFill(keyColorForBlacks(i + 1));
                gc.fillRect(x, 0, widthBlack, heightBlack);
            }
        }
    }

    private Color keyColor(int key, Color color, Note[] notesArray){
        if(scale.containsNote(notesArray[key % NOTES_COUNT])){     // Falta agregar el color naranja para notas seleccionadas por el usuario.
            return Color.YELLOW;
        }
        return color;
    }

    private Color keyColorForWhites(int key){
        return keyColor(key, Color.WHITE, WHITE_NOTES);
    }

    private Color keyColorForBlacks(int key){
        return keyColor(key, Color.BLACK, BLACK_NOTES);
    }


}