package a_Introductory;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test class for Fibonacci
 */
public class FibonacciTest {
    
    @Test
    public void testFib() {
        Fibonacci fib = new Fibonacci();
        
        // Test the first 8 Fibonacci numbers
        assertEquals("Fibonacci number 0 should be 0", 0, fib.fib(0));
        assertEquals("Fibonacci number 1 should be 1", 1, fib.fib(1));
        assertEquals("Fibonacci number 2 should be 1", 1, fib.fib(2));
        assertEquals("Fibonacci number 3 should be 2", 2, fib.fib(3));
        assertEquals("Fibonacci number 4 should be 3", 3, fib.fib(4));
        assertEquals("Fibonacci number 5 should be 5", 5, fib.fib(5));
        assertEquals("Fibonacci number 6 should be 8", 8, fib.fib(6));
        assertEquals("Fibonacci number 7 should be 13", 13, fib.fib(7));
    }
}

