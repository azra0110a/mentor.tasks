package az.itbrains;

public class Main{
    public static void main() {
        TreasureHunt first=new TreasureHunt("coin","turkiye",3432,12, true);
        first.displayResult();
        first.findTreasure();
        first.startMission();
    }
}
