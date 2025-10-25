package exceptions.accountOutOfFundsException;

public class AccountOutOfFundsException extends RuntimeException {
    private static final String DEFAULT_MESSAGE = "The Account is out of funds.";

    public AccountOutOfFundsException() {
        this(DEFAULT_MESSAGE);
    }

    public AccountOutOfFundsException(String errorMessage) {
        super(errorMessage);
    }
}
