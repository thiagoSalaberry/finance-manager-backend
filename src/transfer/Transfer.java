package transfer;

import account.Account;
import transaction.Transaction;

public class Transfer extends Transaction {
    private static int INITIAL_ID = 0;
    private Account origin;
    private Account destination;

    public Transfer(String desc, double amount, Account origin, Account destination) {
        super(INITIAL_ID++, desc, amount);
        this.origin = origin;
        this.destination = destination;
    }

    public Account getOrigin() {
        return origin;
    }

    public Account getDestination() {
        return destination;
    }
}
