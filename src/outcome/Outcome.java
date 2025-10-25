package outcome;

import account.Account;
import transaction.Transaction;

public class Outcome extends Transaction {
    private static int INITIAL_ID = 0;
    private String category;
    private Account account;

    public Outcome(String desc, double amount, String category, Account account) {
        super(INITIAL_ID, desc, amount);
        this.category = category;
        this.account = account;
    }

    public String getCategory() {
        return category;
    }

    public boolean is(int id) {
        return super.getId() == id;
    }

    @Override
    public String toString() {
        return String.format("Outcome\n%s | Account: %s | Category: %s", super.toString(), account.getName(), category);
    }
}
