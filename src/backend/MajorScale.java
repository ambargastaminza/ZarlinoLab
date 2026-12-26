package backend;

public class MajorScale extends Scale {

    private static final int[] PATTERN = {2, 2, 1, 2, 2, 2, 1};
    // 2-2-1-2-2-2-1
    public MajorScale(Note keyNote){
        super(keyNote, PATTERN);
    }

    @Override
    public Scale transposeScale(int semitones){
        return new MajorScale(super.getKeyNote().transpose(semitones));
    }
}
