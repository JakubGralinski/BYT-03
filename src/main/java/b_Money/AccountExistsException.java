package b_Money;

public class AccountExistsException extends Exception {
    public AccountExistsException() {
        super("Account already exists");
    }
}
