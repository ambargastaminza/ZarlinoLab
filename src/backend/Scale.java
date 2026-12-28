package backend;

import java.util.ArrayList;
import java.util.List;

import static backend.Note.NOTES_COUNT;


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

    public List<Chord> getChords(){
        List<Chord> chords = new ArrayList<>();
        for(int i = 0; i < NOTES_COUNT; i++){
            Note root = notes.get(i);
            Note third = notes.get((i+2) % NOTES_COUNT);
            Note fifth = notes.get((i+4) % NOTES_COUNT);
            chords.add(new Chord(root, third, fifth));
        }
        return chords;
    }

    public boolean containsNote(Note note){
        return notes.contains(note);
    }
}
