package rippling.machine.coding.factory;

public class RollNumberGenerator {

    private static int counter = 1;

    public static int getNextRollNumber() {
        return counter++; // starts from 1
    }
}
