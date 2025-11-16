package b_Money;

public class Account {
    private Money content;
    private String accountholder;
    
    public Account(String accountholder, Currency currency) {
        this.accountholder = accountholder;
        this.content = new Money(0, currency);
    }
    
    public void deposit(Money money) {
        content = content.add(money);
    }
    
    public void withdraw(Money money) {
        content = content.sub(money);
    }
    
    public Money getBalance() {
        return content;
    }
    
    // Transfers money from this account to another account
    // FIXED: Corrected the order - subtract from this account and add to target
    public void transfer(Money amount, Account target) {
        this.withdraw(amount);
        target.deposit(amount);
    }
    
    @Override
    public String toString() {
        return "Account[" + accountholder + ", " + content.toString() + "]";
    }
    
    public void addTimedPayment(String id, Integer interval, Integer next, Money amount, Bank tobank, String toaccount) {
        // Simplified: not implemented in this version
    }
    
    public void removeTimedPayment(String id) {
        // Simplified: not implemented in this version
    }
    
    // Executes all timed payments that are due
    public void tick() {
        // Simplified: not implemented in this version
    }
}
