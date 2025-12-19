package week03;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * DataFlowExampleTest - Tests designed using Data Flow Analysis
 * 
 * TEST DESIGN APPROACH:
 * =====================
 * These tests are designed using DATA FLOW TESTING principles:
 * 
 * 1. Identify all DEF-USE pairs in the code
 * 2. Design tests to cover all-uses (each definition reaches all uses)
 * 3. Ensure def-clear paths (no redefinition between def and use)
 * 
 * COVERAGE GOALS:
 * - All-Defs Coverage: Each definition tested at least once
 * - All-Uses Coverage: Each def-use pair tested
 * - Combined with structural coverage (nodes/edges)
 * 
 * This demonstrates how data flow analysis improves test design
 * beyond simple structural coverage.
 */
public class DataFlowExampleTest {
    
    private DataFlowExample example;
    
    @BeforeEach
    public void setUp() {
        example = new DataFlowExample();
    }
    
    // ========== Linear Flow Tests ==========
    
    /**
     * Test linearFlow method
     * 
     * DATA FLOW COVERAGE:
     * - DEF(x): parameter → USE: line 3
     * - DEF(y): line 2 → USE: line 3
     * - DEF(result): line 3 → USE: line 4
     * 
     * Since this is linear (no branches), one test achieves all-uses coverage.
     */
    @Test
    @DisplayName("Linear flow - all-uses coverage with single test")
    public void testLinearFlow() {
        int result = example.linearFlow(5);
        // result = 5 + 10 = 15
        assertEquals(15, result);
    }
    
    @Test
    @DisplayName("Linear flow - negative input")
    public void testLinearFlowNegative() {
        int result = example.linearFlow(-3);
        // result = -3 + 10 = 7
        assertEquals(7, result);
    }
    
    // ========== Conditional Flow Tests ==========
    
    /**
     * Test conditionalFlow with positive input
     * 
     * DATA FLOW PATH:
     * - DEF(x): parameter
     * - P-USE(x): line 2 (condition) → TRUE PATH
     * - C-USE(x): line 3 (x * 2)
     * - DEF(result): line 3
     * - USE(result): line 5
     * 
     * This covers the def-use pair (line 3 DEF → line 5 USE)
     */
    @Test
    @DisplayName("Conditional flow - positive branch (x > 0)")
    public void testConditionalFlowPositive() {
        int result = example.conditionalFlow(5);
        // x > 0, so result = 5 * 2 = 10
        assertEquals(10, result);
    }
    
    /**
     * Test conditionalFlow with non-positive input
     * 
     * DATA FLOW PATH:
     * - DEF(x): parameter
     * - P-USE(x): line 2 (condition) → FALSE PATH
     * - C-USE(x): line 4 (x * -1)
     * - DEF(result): line 4
     * - USE(result): line 5
     * 
     * This covers the def-use pair (line 4 DEF → line 5 USE)
     * 
     * Together with testConditionalFlowPositive, we achieve ALL-USES coverage.
     */
    @Test
    @DisplayName("Conditional flow - negative branch (x ≤ 0)")
    public void testConditionalFlowNegative() {
        int result = example.conditionalFlow(-5);
        // x ≤ 0, so result = -5 * -1 = 5
        assertEquals(5, result);
    }
    
    @Test
    @DisplayName("Conditional flow - boundary case (x = 0)")
    public void testConditionalFlowZero() {
        int result = example.conditionalFlow(0);
        // x = 0 (not > 0), so result = 0 * -1 = 0
        assertEquals(0, result);
    }
    
    // ========== Multiple Definitions Tests ==========
    
    /**
     * Test multipleDefinitions - path with both conditions true
     * 
     * DATA FLOW PATH:
     * - DEF(value): line 1 (value = 0)
     * - DEF(value): line 2 (value = x * 10)
     * - P-USE(value): line 3 (value > 100) → TRUE
     * - DEF(value): line 4 (value = value / 2)
     * - USE(value): line 5
     * 
     * This tests the longest def-use chain.
     */
    @Test
    @DisplayName("Multiple definitions - x > 0 and value > 100")
    public void testMultipleDefinitionsHighValue() {
        int result = example.multipleDefinitions(15);
        // value = 15 * 10 = 150
        // 150 > 100, so value = 150 / 2 = 75
        assertEquals(75, result);
    }
    
    /**
     * Test multipleDefinitions - first condition true, second false
     * 
     * DATA FLOW PATH:
     * - DEF(value): line 1
     * - DEF(value): line 2 (value = x * 10)
     * - P-USE(value): line 3 → FALSE
     * - USE(value): line 5
     * 
     * This tests intermediate def-use path.
     */
    @Test
    @DisplayName("Multiple definitions - x > 0 but value ≤ 100")
    public void testMultipleDefinitionsLowValue() {
        int result = example.multipleDefinitions(5);
        // value = 5 * 10 = 50
        // 50 not > 100, so value remains 50
        assertEquals(50, result);
    }
    
    /**
     * Test multipleDefinitions - first condition false
     * 
     * DATA FLOW PATH:
     * - DEF(value): line 1 (value = 0)
     * - USE(value): line 5
     * 
     * This tests the shortest def-use path.
     * All-uses coverage requires testing ALL three paths!
     */
    @Test
    @DisplayName("Multiple definitions - x ≤ 0")
    public void testMultipleDefinitionsNonPositive() {
        int result = example.multipleDefinitions(-5);
        // x ≤ 0, so value remains 0
        assertEquals(0, result);
    }
    
    // ========== Loop Data Flow Tests ==========
    
    /**
     * Test loop with zero iterations
     * 
     * DATA FLOW PATH:
     * - DEF(sum): line 1 (sum = 0)
     * - LOOP: not entered (n = 0)
     * - USE(sum): line 4
     * 
     * IMPORTANT: This tests the def-use pair WITHOUT loop execution.
     */
    @Test
    @DisplayName("Loop data flow - zero iterations")
    public void testLoopDataFlowZero() {
        int result = example.loopDataFlow(0);
        assertEquals(0, result);
    }
    
    /**
     * Test loop with one iteration
     * 
     * DATA FLOW PATH:
     * - DEF(sum): line 1 (sum = 0)
     * - LOOP iteration 1:
     *   - DEF(i): i = 1
     *   - P-USE(i): condition (1 <= 1) → TRUE
     *   - C-USE(sum, i): sum = 0 + 1
     *   - DEF(sum): sum = 1
     * - LOOP exit: (2 <= 1) → FALSE
     * - USE(sum): line 4
     * 
     * Tests def-use pair THROUGH one loop iteration.
     */
    @Test
    @DisplayName("Loop data flow - one iteration")
    public void testLoopDataFlowOne() {
        int result = example.loopDataFlow(1);
        assertEquals(1, result); // 1
    }
    
    /**
     * Test loop with multiple iterations
     * 
     * DATA FLOW CHAINS:
     * Iteration 1: DEF(sum)=0 → USE(sum), DEF(sum)=1
     * Iteration 2: DEF(sum)=1 → USE(sum), DEF(sum)=3
     * Iteration 3: DEF(sum)=3 → USE(sum), DEF(sum)=6
     * Iteration 4: DEF(sum)=6 → USE(sum), DEF(sum)=10
     * Iteration 5: DEF(sum)=10 → USE(sum), DEF(sum)=15
     * Exit: DEF(sum)=15 → USE(sum) in return
     * 
     * This creates a DU-PATH! (definition-use path through loop)
     */
    @Test
    @DisplayName("Loop data flow - multiple iterations")
    public void testLoopDataFlowMultiple() {
        int result = example.loopDataFlow(5);
        assertEquals(15, result); // 1+2+3+4+5 = 15
    }
    
    // ========== Array Data Flow Tests ==========
    
    @Test
    @DisplayName("Array data flow - empty array")
    public void testProcessArrayEmpty() {
        int[] result = example.processArray(0);
        assertEquals(0, result.length);
    }
    
    @Test
    @DisplayName("Array data flow - single element")
    public void testProcessArraySingle() {
        int[] result = example.processArray(1);
        // First loop: array[0] = 0 * 2 = 0
        // Second loop: array[0] = 0 + 1 = 1
        assertArrayEquals(new int[]{1}, result);
    }
    
    @Test
    @DisplayName("Array data flow - multiple elements")
    public void testProcessArrayMultiple() {
        int[] result = example.processArray(5);
        // First loop: [0, 2, 4, 6, 8]
        // Second loop: [1, 3, 5, 7, 9]
        assertArrayEquals(new int[]{1, 3, 5, 7, 9}, result);
    }
    
    // ========== Complex Flow Tests ==========
    
    /**
     * Tests for complexFlow method
     * 
     * CHALLENGE: This method has 3 branches + additional logic.
     * Identify all def-use pairs and determine minimum tests
     * needed for all-uses coverage.
     */
    
    @Test
    @DisplayName("Complex flow - x > y")
    public void testComplexFlowXGreater() {
        assertEquals(3, example.complexFlow(5, 2)); // 5 - 2 = 3
    }
    
    @Test
    @DisplayName("Complex flow - x < y")
    public void testComplexFlowXLess() {
        assertEquals(3, example.complexFlow(2, 5)); // 5 - 2 = 3
    }
    
    @Test
    @DisplayName("Complex flow - x == y")
    public void testComplexFlowXEquals() {
        assertEquals(6, example.complexFlow(3, 3)); // 3 + 3 = 6
    }
    
    @Test
    @DisplayName("Complex flow - result becomes negative")
    public void testComplexFlowNegativeResult() {
        // When x > y but result < 0: Not possible with x-y when x > y
        // When x < y: y - x is always positive
        // When x == y: x + y with positive numbers is positive
        
        // Test with negative inputs
        assertEquals(3, example.complexFlow(-5, -2)); // |-5 - (-2)| = |-3| = 3
    }
    
    // ========== Instance Field Tests ==========
    
    /**
     * Test interprocedural data flow
     * 
     * DEF-USE across methods:
     * - DEF(instanceValue): setAndCompute
     * - USE(instanceValue): getComputed
     * 
     * This is INTERPROCEDURAL data flow!
     */
    @Test
    @DisplayName("Instance field data flow")
    public void testInstanceFieldFlow() {
        example.setAndCompute(5);
        // instanceValue = 5 * 2 = 10
        int result = example.getComputed();
        assertEquals(10, result);
    }
    
    // ========== Anomaly Detection Tests ==========
    
    /**
     * Test method with data flow anomalies
     * 
     * ANOMALIES DETECTED:
     * 1. 'unused' is defined but never used (DU anomaly)
     * 2. 'value' is defined twice before use (DD anomaly)
     * 
     * These anomalies suggest potential bugs or dead code.
     * Static analysis tools can detect these!
     */
    @Test
    @DisplayName("Method with data flow anomalies")
    public void testAnomalyExample() {
        int result = example.anomalyExample(7);
        assertEquals(7, result);
        // Note: This test passes, but code has anomalies!
        // Anomalies don't always cause failures but indicate poor code quality.
    }
    
    // ========== Coverage Summary ==========
    
    /**
     * COVERAGE ACHIEVED:
     * ==================
     * 
     * This test suite demonstrates:
     * 
     * 1. ALL-USES COVERAGE: Every def-use pair is tested
     * 2. EDGE COVERAGE: All control flow edges are covered
     * 3. LOOP COVERAGE: Loops tested with 0, 1, and multiple iterations
     * 4. PATH DIVERSITY: Different paths through conditional logic
     * 
     * DATA FLOW TESTING BENEFITS:
     * - Found all variable usage patterns
     * - Ensured variables work correctly in all contexts
     * - Detected potential anomalies (unused variables, etc.)
     * 
     * COMPARISON TO STRUCTURAL TESTING:
     * - Structural (edge coverage) might miss some usage patterns
     * - Data flow adds semantic meaning to test design
     * - Together, they provide comprehensive testing
     */
}
