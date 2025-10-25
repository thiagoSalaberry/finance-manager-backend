package exceptions.noSuchAccount;

public class NoSuchAccount extends Exception {
    private static final String DEFAULT_MESSAGE = "The Account does not exist.";

    public NoSuchAccount() {
        this(DEFAULT_MESSAGE);
    }

    public NoSuchAccount(String errorMessage) {
        super(errorMessage);
    }
}
