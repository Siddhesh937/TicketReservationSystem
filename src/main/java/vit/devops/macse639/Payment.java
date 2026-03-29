package vit.devops.macse639;
import java.util.*;
class Payment {
    private double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public double getAmount() { return amount; }

    public void setAmount(double amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative.");
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Payment { Amount: Rs." + amount + " }";
    }
}
