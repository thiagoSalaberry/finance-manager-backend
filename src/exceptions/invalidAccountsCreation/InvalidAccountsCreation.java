package exceptions.invalidAccountsCreation;

public class InvalidAccountsCreation extends Exception {
    private static final String DEFAULT_MESSAGE = "The sum of the Account's percentages must equal 100.";

    public InvalidAccountsCreation() {
        this(DEFAULT_MESSAGE);
    }

    public InvalidAccountsCreation(String errorMessage) {
        super(errorMessage);
    }
}
