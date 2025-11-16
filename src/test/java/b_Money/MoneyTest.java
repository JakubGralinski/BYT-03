package b_Money;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Test class for Money
 */
public class MoneyTest {
    private Currency SEK, EUR, USD;
    private Money money1, money2, money3;
    
    @Before
    public void setUp() throws Exception {
        // Set up currencies with different exchange rates
        SEK = new Currency("SEK", 1.0);
        EUR = new Currency("EUR", 1.5);
        USD = new Currency("USD", 1.2);
        
        // Create Money objects for testing
        money1 = new Money(10000, SEK); // 100.00 SEK
        money2 = new Money(5000, SEK);  // 50.00 SEK
        money3 = new Money(10000, EUR); // 100.00 EUR (worth 150.00 in universal)
    }
    
    @Test
    public void testGetAmount() {
        // Testing that getAmount() returns the correct amount value
        assertEquals("Money1 amount should be 10000", Integer.valueOf(10000), money1.getAmount());
        assertEquals("Money2 amount should be 5000", Integer.valueOf(5000), money2.getAmount());
    }
    
    @Test
    public void testGetCurrency() {
        // Testing that getCurrency() returns the correct Currency object
        assertEquals("Money1 currency should be SEK", SEK, money1.getCurrency());
        assertEquals("Money3 currency should be EUR", EUR, money3.getCurrency());
    }
    
    @Test
    public void testToString() {
        // Testing String representation of Money
        // Should use the Currency's formatAmount method
        assertEquals("Money1 should format as '100.00 SEK'", "100.00 SEK", money1.toString());
        assertEquals("Money2 should format as '50.00 SEK'", "50.00 SEK", money2.toString());
        assertEquals("Money3 should format as '100.00 EUR'", "100.00 EUR", money3.toString());
    }
    
    @Test
    public void testUniversalValue() {
        // Testing conversion to universal currency value
        // 10000 SEK at rate 1.0 should be 10000 in universal
        assertEquals("Money1 universal value should be 10000", Integer.valueOf(10000), money1.universalValue());
        
        // 10000 EUR at rate 1.5 should be 15000 in universal
        assertEquals("Money3 universal value should be 15000", Integer.valueOf(15000), money3.universalValue());
    }
    
    @Test
    public void testEquals() {
        // Testing Money equality based on universal value
        Money money4 = new Money(10000, SEK); // Same as money1
        Money money5 = new Money(15000, SEK); // Different amount
        
        assertTrue("money1 should equal money4 (same amount, same currency)", money1.equals(money4));
        assertFalse("money1 should not equal money2 (different amounts)", money1.equals(money2));
        assertFalse("money1 should not equal money5", money1.equals(money5));
    }
    
    @Test
    public void testAdd() {
        // Testing addition of Money objects
        // Adding 100.00 SEK + 50.00 SEK should give 150.00 SEK
        Money result = money1.add(money2);
        assertEquals("100.00 + 50.00 should equal 150.00", Integer.valueOf(15000), result.getAmount());
        assertEquals("Result currency should be SEK", SEK, result.getCurrency());
        
        // Adding Money with different currencies (should convert)
        Money result2 = money1.add(money3);
        // money3 is 100 EUR = 15000 universal, converting to SEK (rate 1.0) = 15000
        // money1 is 10000 SEK
        // Total should be 25000 SEK
        assertEquals("100 SEK + 100 EUR should convert properly", Integer.valueOf(25000), result2.getAmount());
    }
    
    @Test
    public void testSub() {
        // Testing subtraction of Money objects
        // Subtracting 100.00 SEK - 50.00 SEK should give 50.00 SEK
        Money result = money1.sub(money2);
        assertEquals("100.00 - 50.00 should equal 50.00", Integer.valueOf(5000), result.getAmount());
        assertEquals("Result currency should be SEK", SEK, result.getCurrency());
    }
    
    @Test
    public void testIsZero() {
        // Testing if Money amount is zero
        Money zeroMoney = new Money(0, SEK);
        assertTrue("Money with amount 0 should return true for isZero()", zeroMoney.isZero());
        assertFalse("Money with non-zero amount should return false for isZero()", money1.isZero());
    }
    
    @Test
    public void testNegate() {
        // Testing negation of Money amount
        Money negated = money1.negate();
        assertEquals("Negated amount should be -10000", Integer.valueOf(-10000), negated.getAmount());
        assertEquals("Currency should remain the same", SEK, negated.getCurrency());
        
        // Double negation should give original value
        Money doubleNegated = negated.negate();
        assertEquals("Double negation should give original amount", money1.getAmount(), doubleNegated.getAmount());
    }
    
    @Test
    public void testCompareTo() {
        // Testing comparison of Money objects
        // Comparison is based on universal values
        assertTrue("money1 (10000 SEK) should be less than money3 (10000 EUR)", money1.compareTo(money3) < 0);
        assertTrue("money3 (10000 EUR) should be greater than money1 (10000 SEK)", money3.compareTo(money1) > 0);
        
        Money money4 = new Money(10000, SEK);
        assertEquals("money1 should be equal to money4", 0, money1.compareTo(money4));
    }
}

