package backend;

public class MinorScale extends Scale {

    private static final int[] PATTERN = {2, 1, 2, 2, 1, 2, 2};
    // 2-1-2-2-1-2-2
    public MinorScale(Note keyNote){
        super(keyNote, PATTERN);
    }

    @Override
    public Scale transposeScale(int semitones){
        return new MinorScale(super.getKeyNote().transpose(semitones));
    }
}