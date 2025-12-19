package week01;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * SimpleCalculatorTest - Unit tests for SimpleCalculator
 * 
 * This test class demonstrates:
 * - Basic JUnit syntax and annotations
 * - Testing normal cases
 * - Testing edge cases
 * - Testing error conditions
 * - Test organization and naming
 */
public class SimpleCalculatorTest {
    
    private SimpleCalculator calculator;
    
    /**
     * Set up test fixture before each test
     * This runs before EVERY test method
     */
    @BeforeEach
    public void setUp() {
        calculator = new SimpleCalculator();
        System.out.println("Setting up test...");
    }
    
    /**
     * Clean up after each test
     * This runs after EVERY test method
     */
    @AfterEach
    public void tearDown() {
        calculator = null;
        System.out.println("Test completed.\n");
    }
    
    // ========== Addition Tests ==========
    
    @Test
    @DisplayName("Test addition of two positive numbers")
    public void testAddPositiveNumbers() {
        int result = calculator.add(5, 3);
        assertEquals(8, result, "5 + 3 should equal 8");
    }
    
    @Test
    @DisplayName("Test addition with negative numbers")
    public void testAddNegativeNumbers() {
        assertEquals(-5, calculator.add(-2, -3));
        assertEquals(2, calculator.add(5, -3));
    }
    
    @Test
    @DisplayName("Test addition with zero")
    public void testAddWithZero() {
        assertEquals(5, calculator.add(5, 0));
        assertEquals(5, calculator.add(0, 5));
        assertEquals(0, calculator.add(0, 0));
    }
    
    // ========== Subtraction Tests ==========
    
    @Test
    public void testSubtractPositiveNumbers() {
        assertEquals(2, calculator.subtract(5, 3));
        assertEquals(-2, calculator.subtract(3, 5));
    }
    
    @Test
    public void testSubtractWithZero() {
        assertEquals(5, calculator.subtract(5, 0));
        assertEquals(-5, calculator.subtract(0, 5));
    }
    
    // ========== Multiplication Tests ==========
    
    @Test
    public void testMultiplyPositiveNumbers() {
        assertEquals(15, calculator.multiply(5, 3));
    }
    
    @Test
    public void testMultiplyWithZero() {
        assertEquals(0, calculator.multiply(5, 0));
        assertEquals(0, calculator.multiply(0, 5));
    }
    
    @Test
    public void testMultiplyNegativeNumbers() {
        assertEquals(-15, calculator.multiply(5, -3));
        assertEquals(-15, calculator.multiply(-5, 3));
        assertEquals(15, calculator.multiply(-5, -3));
    }
    
    // ========== Division Tests ==========
    
    @Test
    public void testDividePositiveNumbers() {
        assertEquals(2, calculator.divide(6, 3));
        assertEquals(3, calculator.divide(10, 3)); // Integer division
    }
    
    @Test
    @DisplayName("Division by zero should throw ArithmeticException")
    public void testDivideByZero() {
        // Testing that an exception is thrown
        Exception exception = assertThrows(
            ArithmeticException.class,
            () -> calculator.divide(10, 0)
        );
        
        // Optionally verify the exception message
        assertEquals("Cannot divide by zero", exception.getMessage());
    }
    
    @Test
    public void testDivideNegativeNumbers() {
        assertEquals(-2, calculator.divide(6, -3));
        assertEquals(-2, calculator.divide(-6, 3));
        assertEquals(2, calculator.divide(-6, -3));
    }
    
    // ========== Absolute Value Tests ==========
    
    @Test
    public void testAbsPositive() {
        assertEquals(5, calculator.abs(5));
    }
    
    @Test
    public void testAbsNegative() {
        assertEquals(5, calculator.abs(-5));
    }
    
    @Test
    public void testAbsZero() {
        assertEquals(0, calculator.abs(0));
    }
    
    // ========== Power Tests ==========
    
    @Test
    public void testPowerPositiveExponent() {
        assertEquals(8, calculator.power(2, 3));
        assertEquals(1, calculator.power(5, 0));
        assertEquals(5, calculator.power(5, 1));
    }
    
    @Test
    public void testPowerNegativeBase() {
        assertEquals(-8, calculator.power(-2, 3));
        assertEquals(16, calculator.power(-2, 4));
    }
    
    @Test
    @DisplayName("Power with negative exponent should throw exception")
    public void testPowerNegativeExponent() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.power(2, -1)
        );
    }
    
    // ========== Even Number Tests ==========
    
    @Test
    public void testIsEvenTrue() {
        assertTrue(calculator.isEven(2));
        assertTrue(calculator.isEven(0));
        assertTrue(calculator.isEven(-4));
    }
    
    @Test
    public void testIsEvenFalse() {
        assertFalse(calculator.isEven(3));
        assertFalse(calculator.isEven(-3));
    }
    
    // ========== Maximum Tests ==========
    
    @Test
    public void testMax() {
        assertEquals(5, calculator.max(5, 3));
        assertEquals(5, calculator.max(3, 5));
        assertEquals(5, calculator.max(5, 5));
        assertEquals(0, calculator.max(-5, 0));
    }
    
    // ========== Factorial Tests ==========
    
    @Test
    public void testFactorialNormalCases() {
        assertEquals(1, calculator.factorial(0));
        assertEquals(1, calculator.factorial(1));
        assertEquals(2, calculator.factorial(2));
        assertEquals(6, calculator.factorial(3));
        assertEquals(24, calculator.factorial(4));
        assertEquals(120, calculator.factorial(5));
    }
    
    @Test
    @DisplayName("Factorial of negative number should throw exception")
    public void testFactorialNegative() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.factorial(-1)
        );
    }
    
    // ========== Grouped Tests Example ==========
    
    @Nested
    @DisplayName("Arithmetic Operations Tests")
    class ArithmeticTests {
        
        @Test
        @DisplayName("Combined operations test")
        public void testCombinedOperations() {
            // Test: (5 + 3) * 2 - 4 = 12
            int step1 = calculator.add(5, 3);        // 8
            int step2 = calculator.multiply(step1, 2); // 16
            int result = calculator.subtract(step2, 4); // 12
            
            assertEquals(12, result);
        }
    }
    
    // ========== Test Suite Information ==========
    
    @BeforeAll
    public static void initTestSuite() {
        System.out.println("=================================");
        System.out.println("Starting SimpleCalculator Tests");
        System.out.println("=================================\n");
    }
    
    @AfterAll
    public static void completeTestSuite() {
        System.out.println("\n=================================");
        System.out.println("All tests completed!");
        System.out.println("=================================");
    }
}
