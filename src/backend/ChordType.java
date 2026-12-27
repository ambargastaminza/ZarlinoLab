package backend;

public enum ChordType {
    MAJOR(4, 3, ""), MINOR(3, 4, "m"), DIM(3, 3, "dim"), AUG(4, 4, "aug");
    private final int firstDist;
    private final int secondDist;
    private final String suffix;

    ChordType(int firstDist, int secondDist, String suffix){
        this.firstDist = firstDist;
        this.secondDist = secondDist;
        this.suffix = suffix;
    }

    private boolean isTypeOf(int distance1, int distance2){
        return distance1 == firstDist && distance2 == secondDist;
    }

    public static ChordType raiseType(int dist1, int dist2){
        ChordType[] chordTypes = ChordType.values();
        for (int i = 0; i < chordTypes.length; i++){
            if(chordTypes[i].isTypeOf(dist1, dist2)){
                return chordTypes[Math.floorMod(i, chordTypes.length)];
            }
        }
        throw new InvalidChordException("The provided chord does not exist");
    }

    @Override
    public String toString(){
        return suffix;
    }
}
