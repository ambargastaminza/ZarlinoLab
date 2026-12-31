package backend;

public enum Note {
    C("Do", "C"), C_SHARP("Do#", "C#"), D("Re", "D"), D_SHARP("Re#", "D#"), E("Mi", "E"), F("Fa", "F"), F_SHARP("Fa#", "F#"), G("Sol", "G"), G_SHARP("Sol#", "G#"), A("La", "A"), A_SHARP("La#", "A#"), B("Si", "B");

    private String latinName;
    private String americanName;

    public static final int NOTES_COUNT = Note.values().length;

    Note(String latinName, String americanName){
        this.latinName = latinName;
        this.americanName = americanName;
    }

    public String getLatinName(){
        return latinName;
    }

    public String getAmericanName(){
        return americanName;
    }

    public Note transpose(int semitones){
        Note[] notes = values();
        int index = Math.floorMod(ordinal() + semitones, NOTES_COUNT);
        return notes[index];
    }

    public int getDistance(Note other){
        return Math.floorMod(other.ordinal() - ordinal(), NOTES_COUNT);
    }

    @Override
    public String toString(){
        return latinName;       // El toString() devuelve el nombre latino (provisorio - ver cómo resolver)
    }
}
