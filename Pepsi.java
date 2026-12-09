public class Pepsi {
      private static int cansCreated = 0;

    private int canNumber;

    public Pepsi() {
        cansCreated += 1;
        canNumber = cansCreated;
    }

    @Override
    public String toString() {
        return String.format("Better Coke, %d/%d",
                canNumber, cansCreated);
    }
}
