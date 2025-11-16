package b_Money;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, Account> accountMap = new HashMap<>();
    private Currency currency;
    
    // Creates a new Bank with specified currency
    public Bank(Currency currency) {
        this.currency = currency;
    }
    
    // Opens a new account in this Bank
    public Account openAccount(String accountid) throws AccountExistsException {
        if (accountMap.containsKey(accountid)) {
            throw new AccountExistsException();
        }
        Account account = new Account(accountid, currency);
        accountMap.put(accountid, account);
        return account;
    }
    
    // Deposits money into an account
    public void deposit(String accountid, Money money) throws AccountDoesNotExistException {
        Account account = accountMap.get(accountid);
        if (account == null) {
            throw new AccountDoesNotExistException();
        }
        account.deposit(money);
    }
    
    // Withdraws money from an account
    public void withdraw(String accountid, Money money) throws AccountDoesNotExistException {
        Account account = accountMap.get(accountid);
        if (account == null) {
            throw new AccountDoesNotExistException();
        }
        account.withdraw(money);
    }
    
    // Gets the balance of an account
    // FIXED: Now throws exception instead of returning null when account doesn't exist
    public Money getBalance(String accountid) throws AccountDoesNotExistException {
        Account account = accountMap.get(accountid);
        if (account == null) {
            throw new AccountDoesNotExistException();
        }
        return account.getBalance();
    }
    
    // Transfers money between accounts within this bank
    // FIXED: Now checks both source and target accounts exist before transferring
    public void transfer(String fromaccount, String toaccount, Money amount) throws AccountDoesNotExistException {
        Account from = accountMap.get(fromaccount);
        Account to = accountMap.get(toaccount);
        
        if (from == null || to == null) {
            throw new AccountDoesNotExistException();
        }
        
        from.transfer(amount, to);
    }
    
    // Adds a timed payment to an account
    public void addTimedPayment(String accountid, String payid, Integer interval, Integer next, Money amount, Bank tobank, String toaccount) {
        Account account = accountMap.get(accountid);
        if (account != null) {
            account.addTimedPayment(payid, interval, next, amount, tobank, toaccount);
        }
    }
    
    // Executes all timed payments that are due for all accounts
    public void tick() {
        for (Account account : accountMap.values()) {
            account.tick();
        }
    }
    
    // Gets the currency used by this Bank
    public Currency getCurrency() {
        return currency;
    }
}
