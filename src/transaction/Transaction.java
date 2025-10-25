package transaction;

import java.time.LocalDate;

public abstract class Transaction {
    private LocalDate createdAt;
    private int id;
    private String desc;
    private double amount;

    public Transaction(int id, String desc, double amount) {
        createdAt = LocalDate.now();
        this.id = id;
        this.desc = desc;
        this.amount = amount;
    }
    
    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public int getId() {
        return id;
    }

    public String getDesc() {
        return desc;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return String.format("Created at: %s | ID: %s | Description: %s | Amount: %.2f", createdAt, id, desc, amount);
    }
}
