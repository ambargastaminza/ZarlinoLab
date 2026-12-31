package backend;

public class Tester {
    static void main() {
            for (Note note : Note.values()) {
                Scale scale = new MajorScale(note);
                System.out.println(note + ": " + scale.getNotes());
                for (int degree = 1; degree <= 7; degree++) {
                    System.out.print(scale.getChord(degree) + "  ");
                }
                System.out.println();
            }
        }
}
