package income;

import transaction.Transaction;

public class Income extends Transaction {
    private static int INITIAL_ID = 0;
    private String category;

    public Income(String desc, double amount, String category) {
        super(INITIAL_ID++, desc, amount);
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public boolean is(int id) {
        return super.getId() == id;
    }

    @Override
    public String toString() {
        return String.format("Income\n%s | Category: %s", super.toString(), category);
    }
}
