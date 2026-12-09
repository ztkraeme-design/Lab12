/**
 * CashRegister models a Cash Register.
 *
 * @author Daniel Masker <dtmasker@mtu.edu>
 */
public class CashRegister {

    private double money = 0;

    /**
     * Instantiates a CashRegister object with an amount of money in it.
     *
     * @param money the amount of money in the register
     */
    public CashRegister(double money) {
        this.money = money;
    }

    /**
     * Adds money to the CashRegister from a purchase.
     *
     * @param money the amount of money from the purchase
     */
    public void purchase(double money) {
        if (money < 0) {
            System.out.println(
                "You can't buy something for a negative amount!");
            return;
        }
        this.money += money;
    }

    /**
     * Removes money from the CashRegister from a refund.
     *
     * @param money the amount of money for the refund.
     */
    public void refund(double money) {
        if (this.money - money < 0) {
            System.out.println(
                "You can't refund more than is in the register!");
            return;
        }
        if (money < 0) {
            System.out.println(
                "You can't refund a negative amount!");
            return;
        }
        this.money -= money*1.1;
    }

    public static void main(String[] args) {
        CashRegister register = new CashRegister(10);

        register.money = 100;
        
        System.out.println(register.money);
                 
        register.purchase(19.99);

        register.refund(6.30);

        System.out.println(register.money);

        //register.refund(1000);

        //register.purchase(-10);
    }
}
