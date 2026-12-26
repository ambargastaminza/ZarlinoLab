package backend;

import java.util.List;

public class Chord {
    private final Note root;
    private final Note third;
    private final Note fifth;
    private final Scale scale;

    public Chord(Note root, Note third, Note fifth, Scale scale){
        this.root = root;
        this.third = third;
        this.fifth = fifth;
        this.scale = scale;
    }

    public Chord transposeChord(int semitones){
        Scale transpSc = scale.transposeScale(semitones);
        Note newRoot = root.transpose(semitones);
        List<Note> notes = scale.getNotes();
        int rootIdx = notes.indexOf(newRoot);
        Note newThird = notes.get(rootIdx + 2);
        Note newFifth = notes.get(rootIdx + 4);
        return new Chord(newRoot, newThird, newFifth, transpSc);
    }

    public String getGrade(){
        String[] grades = {"i", "ii", "iii", "iv", "v", "vi", "vii", "viii"};
        int grade = scale.getNotes().indexOf(root);
        return grades[grade];
    }
}
