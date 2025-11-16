package b_Money;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Test class for Bank
 */
public class BankTest {
    private Currency SEK;
    private Bank bank;
    
    @Before
    public void setUp() throws Exception {
        SEK = new Currency("SEK", 1.0);
        bank = new Bank(SEK);
    }
    
    @Test
    public void testOpenAccount() throws AccountExistsException {
        // Testing account opening
        Account acc = bank.openAccount("Alice");
        assertNotNull("Opened account should not be null", acc);
    }
    
    @Test(expected = AccountExistsException.class)
    public void testOpenDuplicateAccount() throws AccountExistsException {
        // Testing that opening a duplicate account throws exception
        bank.openAccount("Alice");
        bank.openAccount("Alice"); // Should throw AccountExistsException
    }
    
    @Test
    public void testDeposit() throws AccountExistsException, AccountDoesNotExistException {
        // Testing deposit through bank
        bank.openAccount("Alice");
        Money deposit = new Money(10000, SEK);
        bank.deposit("Alice", deposit);
        
        Money balance = bank.getBalance("Alice");
        assertEquals("Balance should be 10000 after deposit", Integer.valueOf(10000), balance.getAmount());
    }
    
    @Test(expected = AccountDoesNotExistException.class)
    public void testDepositNonExistentAccount() throws AccountDoesNotExistException {
        // Testing deposit to non-existent account
        Money deposit = new Money(10000, SEK);
        bank.deposit("NonExistent", deposit); // Should throw AccountDoesNotExistException
    }
    
    @Test
    public void testWithdraw() throws AccountExistsException, AccountDoesNotExistException {
        // Testing withdrawal through bank
        bank.openAccount("Alice");
        Money deposit = new Money(20000, SEK);
        bank.deposit("Alice", deposit);
        
        Money withdrawal = new Money(8000, SEK);
        bank.withdraw("Alice", withdrawal);
        
        Money balance = bank.getBalance("Alice");
        assertEquals("Balance should be 12000 after withdrawal", Integer.valueOf(12000), balance.getAmount());
    }
    
    @Test(expected = AccountDoesNotExistException.class)
    public void testWithdrawNonExistentAccount() throws AccountDoesNotExistException {
        // Testing withdrawal from non-existent account
        Money withdrawal = new Money(5000, SEK);
        bank.withdraw("NonExistent", withdrawal); // Should throw AccountDoesNotExistException
    }
    
    @Test
    public void testGetBalance() throws AccountExistsException, AccountDoesNotExistException {
        // Testing getBalance through bank
        // THIS TEST SHOULD FAIL due to bug in Bank.getBalance()
        // BUG: Returns null instead of throwing exception for non-existent account
        
        bank.openAccount("Alice");
        Money balance = bank.getBalance("Alice");
        assertNotNull("Balance should not be null", balance);
        assertEquals("Initial balance should be 0", Integer.valueOf(0), balance.getAmount());
    }
    
    @Test(expected = AccountDoesNotExistException.class)
    public void testGetBalanceNonExistentAccount() throws AccountDoesNotExistException {
        // Testing getBalance for non-existent account
        // THIS TEST SHOULD FAIL due to bug - returns null instead of throwing exception
        bank.getBalance("NonExistent"); // Should throw AccountDoesNotExistException
    }
    
    @Test
    public void testTransfer() throws AccountExistsException, AccountDoesNotExistException {
        // Testing transfer between accounts in same bank
        // THIS TEST SHOULD FAIL due to multiple bugs:
        // 1. Bank.transfer() doesn't check if target account exists
        // 2. Account.transfer() has reversed logic
        
        bank.openAccount("Alice");
        bank.openAccount("Bob");
        
        // Give Alice some money
        Money initial = new Money(10000, SEK);
        bank.deposit("Alice", initial);
        
        // Transfer 6000 from Alice to Bob
        Money transferAmount = new Money(6000, SEK);
        bank.transfer("Alice", "Bob", transferAmount);
        
        // Expected: Alice should have 4000, Bob should have 6000
        Money aliceBalance = bank.getBalance("Alice");
        Money bobBalance = bank.getBalance("Bob");
        
        assertEquals("Alice should have 4000 after transfer", Integer.valueOf(4000), aliceBalance.getAmount());
        assertEquals("Bob should have 6000 after transfer", Integer.valueOf(6000), bobBalance.getAmount());
    }
    
    @Test(expected = AccountDoesNotExistException.class)
    public void testTransferFromNonExistentAccount() throws AccountExistsException, AccountDoesNotExistException {
        // Testing transfer from non-existent account
        bank.openAccount("Bob");
        Money amount = new Money(5000, SEK);
        bank.transfer("NonExistent", "Bob", amount); // Should throw exception
    }
    
    @Test(expected = AccountDoesNotExistException.class)
    public void testTransferToNonExistentAccount() throws AccountExistsException, AccountDoesNotExistException {
        // Testing transfer to non-existent account
        // THIS TEST SHOULD FAIL due to bug - Bank.transfer() doesn't check target account
        bank.openAccount("Alice");
        Money deposit = new Money(10000, SEK);
        bank.deposit("Alice", deposit);
        
        Money amount = new Money(5000, SEK);
        bank.transfer("Alice", "NonExistent", amount); // Should throw exception
    }
    
    @Test
    public void testGetCurrency() {
        // Testing that bank returns correct currency
        assertEquals("Bank currency should be SEK", SEK, bank.getCurrency());
    }
}

