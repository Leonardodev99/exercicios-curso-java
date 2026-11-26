package entities;

public class Account {
    private String number;
    private String holder;
    private double initialDeposit;
    private final double TAX = 5;

    public Account() {
    }

    public Account(String number, String holder, double initialDeposit) {
        this.number = number;
        this.holder = holder;
        this.initialDeposit = initialDeposit;
    }

    public Account(String number, String holder) {
        this.number = number;
        this.holder = holder;
    }

    public String getNumber() {
        return number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double getInitialDeposit() {
        return initialDeposit;
    }

    public void setInitialDeposit(double initialDeposit) {
        this.initialDeposit = initialDeposit;
    }

    public void depositValue(double amount) {
        initialDeposit += amount;
    }

    public void withdraw(double amount) {
        initialDeposit += - (amount + TAX);
    }

    public double balance() {
        double amount = 0;
        amount += getInitialDeposit();
        return amount;
    }

    public String toString() {
        return "Account "
            + getNumber()
            + ", " + "Holder: "
            + getHolder()
            + " Balance: $ "
            + String.format("%.2f", balance());
    }

    public void print() {
        System.out.println();
        System.out.println("Account data: ");
        System.out.println(toString());
        System.out.println();
    }



}
