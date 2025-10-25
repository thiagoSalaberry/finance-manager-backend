package exceptions.accountAlreadyExists;

public class AccountAlreadyExists extends Exception {
    private static final String DEFAULT_MESSAGE = "Duplicated Account.";

    public AccountAlreadyExists() {
        this(DEFAULT_MESSAGE);
    }

    public AccountAlreadyExists(String errorMessage) {
        super(errorMessage);
    }
}
