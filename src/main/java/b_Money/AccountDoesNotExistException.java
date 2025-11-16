package b_Money;

public class AccountDoesNotExistException extends Exception {
    public AccountDoesNotExistException() {
        super("Account does not exist");
    }
}
