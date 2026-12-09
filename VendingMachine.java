public class VendingMachine {

    private int cokeCans = 0;
    private int drPepperCans = 0;
    private int pepsiCans = 0;
    private int capacity = 0;
    private int dollarsTaken = 0;

    public VendingMachine(int capacity) {
        this.capacity = capacity;
    }
    
    public void restock(int cokeCans, int drPepperCans, int pepsiCans) {
        if (this.cokeCans + this.drPepperCans + this.pepsiCans +
                cokeCans + drPepperCans + pepsiCans > capacity) {
            System.out.println("Restock failed! Too many cans!");
            return;
        }
        this.cokeCans += cokeCans;
        this.drPepperCans += drPepperCans;
        this.pepsiCans += pepsiCans;
    }

    private boolean dollarIsUsed(Dollar dollar) {
        if (dollar.shredded()) {
            System.out.println("That dollar's already used!");
            return true;
        }
        return false;
    }

    public DrPepper buyDrPepper(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (drPepperCans <= 0) {
            System.out.println("There are no Dr Pepper cans remaining!");
            return null;
        }

        dollar.shred();
        drPepperCans -= 1;
        dollarsTaken += 1;
        return new DrPepper();
    }

     public Pepsi buyPepsi(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (pepsiCans <= 0) {
            System.out.println("There are no Pepsi cans remaining!");
            return null;
        }

        dollar.shred();
        pepsiCans -= 1;
        dollarsTaken += 1;
        return new Pepsi();
    }

    public Coke buyCoke(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (cokeCans <= 0) {
            System.out.println("There are no cans of Coke remaining!");
            return null;
        }

        dollar.shred();
        cokeCans -= 1;
        dollarsTaken += 1;
        return new Coke();
    }

    @Override
    public String toString() {
        return String.format(
            "VendingMachine with %d cans of Dr. Pepper, " +
            "%d cans of Coca-Cola, "+
            "%d cans of Pepsi and a capacity of %d.\n" +
            "It has shredded %d dollars.",
                drPepperCans, cokeCans, pepsiCans, capacity, dollarsTaken);
    }
}
