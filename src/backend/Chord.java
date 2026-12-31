package backend;

public class Chord {
    private final Note root;
    private final Note third;
    private final Note fifth;
    private static final String[] grades = {"i", "ii", "iii", "iv", "v", "vi", "vii", "viii"};

    public Chord(Note root, Note third, Note fifth){
        this.root = root;
        this.third = third;
        this.fifth = fifth;
    }

    public Note getRoot() {
        return root;
    }

    public Note getThird() {
        return third;
    }

    public Note getFifth() {
        return fifth;
    }

    public String getdegree(Scale scale){
        int grade = scale.getNotes().indexOf(root);
        return grades[grade];
    }

    public Chord transposeChord(int semitones){
        Note newRoot = root.transpose(semitones);
        Note newThird = third.transpose(semitones);
        Note newFifth = fifth.transpose(semitones);
        return new Chord(newRoot, newThird, newFifth);
    }

    @Override
    public String toString(){
        ChordType chordType = ChordType.raiseType(root.getDistance(third), third.getDistance(fifth));
        return "%s%s".formatted(root.getAmericanName(), chordType.toString());
    }
}
