package backend;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public abstract class Scale {
    private final Note keyNote;
    private final List<Note> notes = new ArrayList<>();
    private final int[] PATTERN;

    public Scale(Note keyNote, int[] PATTERN){
        this.keyNote = keyNote;
        this.PATTERN = PATTERN;
        Note[] notesInOrder = Note.values();
        notes.add(keyNote);
        int idx = keyNote.ordinal();
        for(int i = 0; i < PATTERN.length; i++){
            notes.add(notesInOrder[idx + PATTERN[i]]);
            idx += PATTERN[i];
        }
    }

    public Note getKeyNote(){
        return keyNote;
    }

    public List<Note> getNotes(){
        return notes;
    }

    public abstract Scale transposeScale(int semitones);
}
