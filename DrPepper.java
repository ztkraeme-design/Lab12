public class DrPepper {

    private static int cansCreated = 0;

    private int canNumber;

    public DrPepper() {
        cansCreated += 1;
        canNumber = cansCreated;
    }

    @Override
    public String toString() {
        return String.format("Better-than-delicious Dr Pepper can %d/%d",
                canNumber, cansCreated);
    }
}
