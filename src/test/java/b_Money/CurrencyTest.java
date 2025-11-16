package b_Money;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Test class for Currency
 */
public class CurrencyTest {
    private Currency SEK, EUR, USD;
    
    @Before
    public void setUp() throws Exception {
        // SEK rate = 1.0 (base currency)
        // EUR rate = 1.5 (1 EUR = 1.5 SEK)
        // USD rate = 1.2 (1 USD = 1.2 SEK)
        SEK = new Currency("SEK", 1.0);
        EUR = new Currency("EUR", 1.5);
        USD = new Currency("USD", 1.2);
    }
    
    @Test
    public void testGetName() {
        // Testing that getName() returns the correct currency name
        assertEquals("Currency name should be SEK", "SEK", SEK.getName());
        assertEquals("Currency name should be EUR", "EUR", EUR.getName());
        assertEquals("Currency name should be USD", "USD", USD.getName());
    }
    
    @Test
    public void testGetRate() {
        // Testing that getRate() returns the correct exchange rate
        assertEquals("SEK rate should be 1.0", 1.0, SEK.getRate(), 0.0001);
        assertEquals("EUR rate should be 1.5", 1.5, EUR.getRate(), 0.0001);
        assertEquals("USD rate should be 1.2", 1.2, USD.getRate(), 0.0001);
    }
    
    @Test
    public void testSetRate() {
        // Testing that setRate() properly changes the exchange rate
        Currency testCurrency = new Currency("TEST", 1.0);
        testCurrency.setRate(2.0);
        assertEquals("Rate should be updated to 2.0", 2.0, testCurrency.getRate(), 0.0001);
    }
    
    @Test
    public void testUniversalValue() {
        // Testing conversion to universal currency value
        // 100 SEK at rate 1.0 should be 100 in universal currency
        assertEquals("100 SEK should equal 100 universal", Integer.valueOf(100), SEK.universalValue(100));
        
        // 100 EUR at rate 1.5 should be 150 in universal currency
        assertEquals("100 EUR should equal 150 universal", Integer.valueOf(150), EUR.universalValue(100));
        
        // 100 USD at rate 1.2 should be 120 in universal currency
        assertEquals("100 USD should equal 120 universal", Integer.valueOf(120), USD.universalValue(100));
    }
    
    @Test
    public void testFormatAmount() {
        // Testing amount formatting with currency name
        // Amount 10050 should be formatted as "100.50 SEK" (last 2 digits are decimals)
        assertEquals("10050 should format as '100.50 SEK'", "100.50 SEK", SEK.formatAmount(10050));
        assertEquals("25075 should format as '250.75 EUR'", "250.75 EUR", EUR.formatAmount(25075));
        assertEquals("100 should format as '1.00 USD'", "1.00 USD", USD.formatAmount(100));
    }
    
    @Test
    public void testEquals() {
        // Testing currency equality (case insensitive name comparison)
        Currency sek1 = new Currency("SEK", 1.0);
        Currency sek2 = new Currency("sek", 1.0); // lowercase
        Currency eur1 = new Currency("EUR", 1.5);
        
        assertTrue("SEK should equal SEK (same case)", SEK.equals(sek1));
        assertTrue("SEK should equal sek (different case)", SEK.equals(sek2));
        assertFalse("SEK should not equal EUR", SEK.equals(eur1));
    }
}

