package week01;

/**
 * SimpleCalculator - A basic calculator for demonstrating unit testing
 * 
 * This class provides basic arithmetic operations. We'll use it to learn
 * fundamental testing concepts including:
 * - Writing test cases
 * - Testing normal cases
 * - Testing edge cases
 * - Testing error conditions
 */
public class SimpleCalculator {
    
    /**
     * Adds two integers
     * @param a first operand
     * @param b second operand
     * @return sum of a and b
     */
    public int add(int a, int b) {
        return a + b;
    }
    
    /**
     * Subtracts b from a
     * @param a first operand
     * @param b second operand
     * @return difference (a - b)
     */
    public int subtract(int a, int b) {
        return a - b;
    }
    
    /**
     * Multiplies two integers
     * @param a first operand
     * @param b second operand
     * @return product of a and b
     */
    public int multiply(int a, int b) {
        return a * b;
    }
    
    /**
     * Divides a by b
     * @param a dividend
     * @param b divisor
     * @return quotient (a / b)
     * @throws ArithmeticException if b is zero
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
    
    /**
     * Calculates the absolute value
     * @param n the number
     * @return absolute value of n
     */
    public int abs(int n) {
        return n < 0 ? -n : n;
    }
    
    /**
     * Calculates power (base^exponent)
     * Handles only non-negative exponents
     * @param base the base
     * @param exponent the exponent (must be >= 0)
     * @return base raised to the power of exponent
     * @throws IllegalArgumentException if exponent is negative
     */
    public int power(int base, int exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }
        
        int result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }
    
    /**
     * Checks if a number is even
     * @param n the number to check
     * @return true if n is even, false otherwise
     */
    public boolean isEven(int n) {
        return n % 2 == 0;
    }
    
    /**
     * Finds the maximum of two numbers
     * @param a first number
     * @param b second number
     * @return the larger of a and b
     */
    public int max(int a, int b) {
        return a > b ? a : b;
    }
    
    /**
     * Calculates factorial of n
     * @param n non-negative integer
     * @return factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial not defined for negative numbers");
        }
        
        if (n == 0 || n == 1) {
            return 1;
        }
        
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
