package a_Introductory;

public class Fibonacci {
    
    // Generates the nth Fibonacci number recursively
    public int fib(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            // FIXED: Corrected to use n-1 and n-2 for proper Fibonacci calculation
            return fib(n-1) + fib(n-2);
        }
    }
}

