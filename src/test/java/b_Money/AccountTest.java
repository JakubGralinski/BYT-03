package b_Money;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Test class for Account
 */
public class AccountTest {
    private Currency SEK;
    private Account account1, account2;
    
    @Before
    public void setUp() throws Exception {
        SEK = new Currency("SEK", 1.0);
        account1 = new Account("Alice", SEK);
        account2 = new Account("Bob", SEK);
    }
    
    @Test
    public void testDeposit() {
        // Testing deposit functionality
        // Initial balance should be 0
        assertEquals("Initial balance should be 0", Integer.valueOf(0), account1.getBalance().getAmount());
        
        // Deposit 10000 (100.00 SEK)
        Money deposit1 = new Money(10000, SEK);
        account1.deposit(deposit1);
        assertEquals("Balance after depositing 100.00 should be 10000", Integer.valueOf(10000), account1.getBalance().getAmount());
        
        // Deposit another 5000 (50.00 SEK)
        Money deposit2 = new Money(5000, SEK);
        account1.deposit(deposit2);
        assertEquals("Balance after depositing another 50.00 should be 15000", Integer.valueOf(15000), account1.getBalance().getAmount());
    }
    
    @Test
    public void testWithdraw() {
        // Testing withdrawal functionality
        // First deposit some money
        Money deposit = new Money(20000, SEK);
        account1.deposit(deposit);
        
        // Withdraw 8000 (80.00 SEK)
        Money withdrawal = new Money(8000, SEK);
        account1.withdraw(withdrawal);
        assertEquals("Balance after withdrawing 80.00 from 200.00 should be 12000", Integer.valueOf(12000), account1.getBalance().getAmount());
    }
    
    @Test
    public void testGetBalance() {
        // Testing that getBalance returns the correct balance
        assertEquals("Initial balance should be 0", Integer.valueOf(0), account1.getBalance().getAmount());
        
        Money deposit = new Money(5000, SEK);
        account1.deposit(deposit);
        assertEquals("Balance after deposit should be 5000", Integer.valueOf(5000), account1.getBalance().getAmount());
    }
    
    @Test
    public void testTransfer() {
        // Testing transfer between accounts
        // THIS TEST SHOULD FAIL due to the bug in Account.transfer()
        // BUG: The transfer method adds to source and withdraws from target (reversed logic)
        
        // Setup: Give account1 some money
        Money initial = new Money(10000, SEK);
        account1.deposit(initial);
        
        // Transfer 6000 (60.00 SEK) from account1 to account2
        Money transferAmount = new Money(6000, SEK);
        account1.transfer(transferAmount, account2);
        
        // Expected: account1 should have 4000, account2 should have 6000
        // But due to bug: account1 will have 16000, account2 will have -6000
        assertEquals("Account1 should have 4000 after transferring 6000 from initial 10000", 
                     Integer.valueOf(4000), account1.getBalance().getAmount());
        assertEquals("Account2 should have 6000 after receiving transfer", 
                     Integer.valueOf(6000), account2.getBalance().getAmount());
    }
    
    @Test
    public void testToString() {
        // Testing string representation of Account
        String str = account1.toString();
        assertTrue("toString should contain account holder name", str.contains("Alice"));
        assertTrue("toString should contain balance", str.contains("0.00"));
    }
}

