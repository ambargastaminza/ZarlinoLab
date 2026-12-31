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
        for(int i = 0; i < PATTERN.length-1; i++){
            notes.add(notesInOrder[(idx + PATTERN[i]) % NOTES_COUNT]);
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
        for(int i = 0; i < notes.size(); i++){
            Note root = notes.get(i);
            Note third = notes.get((i+2) % notes.size());
            Note fifth = notes.get((i+4) % notes.size());
            chords.add(new Chord(root, third, fifth));
        }
        return chords;
    }

    public Chord getChord(int degree){
        return getChords().get(degree-1);
    }
  
    public boolean containsNote(Note note){
        return notes.contains(note);
    }
}
