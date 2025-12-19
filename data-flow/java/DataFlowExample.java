package week03;

/**
 * DataFlowExample - Demonstrates Data Flow Testing Concepts
 * 
 * DATA FLOW TESTING THEORY:
 * --------------------------
 * Data flow testing focuses on tracking how data "flows" through a program:
 * 
 * 1. DEFINITION (DEF): Where a variable gets a value
 *    - Assignment: x = 5
 *    - Input: Scanner.nextInt()
 *    - Parameter: method(int x)
 * 
 * 2. USE: Where a variable's value is accessed
 *    - C-USE (computational): in calculations (x + 1)
 *    - P-USE (predicate): in conditions (if x > 0)
 * 
 * 3. DEF-USE PAIR: A definition and a subsequent use of the same variable
 *    - Must be "def-clear": no redefinition between them
 * 
 * COVERAGE CRITERIA:
 * - All-Defs: Each definition reaches at least one use
 * - All-Uses: Each definition reaches all its uses
 * - All-DU-Paths: All def-clear paths from definitions to uses
 * 
 * This class contains methods that illustrate these concepts.
 */
public class DataFlowExample {
    
    /**
     * Simple linear data flow example
     * 
     * CONTROL FLOW GRAPH:
     * [1: DEF(x)] → [2: DEF(y)] → [3: USE(x,y), DEF(result)] → [4: USE(result)]
     * 
     * DEF-USE PAIRS:
     * - x: (Line 1, Line 3) - x defined as parameter, used in addition
     * - y: (Line 2, Line 3) - y defined at line 2, used in addition
     * - result: (Line 3, Line 4) - result defined at line 3, used in return
     * 
     * TEST REQUIREMENTS:
     * - One test is sufficient for all-uses coverage (linear flow)
     */
    public int linearFlow(int x) {
        int y = 10;           // Line 2: DEF(y)
        int result = x + y;   // Line 3: C-USE(x), C-USE(y), DEF(result)
        return result;        // Line 4: C-USE(result)
    }
    
    /**
     * Conditional data flow example
     * 
     * CONTROL FLOW GRAPH:
     *     [1: DEF(result)]
     *            |
     *     [2: P-USE(x)]
     *        /        \
     *    [3: DEF(result)]  [4: DEF(result)]
     *        \        /
     *     [5: USE(result)]
     * 
     * DEF-USE PAIRS for 'result':
     * - (3, 5): result defined at line 3 (if branch), used at line 5
     * - (4, 5): result defined at line 4 (else branch), used at line 5
     * 
     * DEF-USE PAIRS for 'x':
     * - (param, 2): x as parameter, p-used in condition
     * - (param, 3): x as parameter, c-used in computation (if branch)
     * - (param, 4): x as parameter, c-used in computation (else branch)
     * 
     * TEST REQUIREMENTS for All-Uses:
     * - Test 1: x > 0 (covers def-use pairs for true branch)
     * - Test 2: x ≤ 0 (covers def-use pairs for false branch)
     */
    public int conditionalFlow(int x) {
        int result;                  // Line 1: DEF(result) - uninitialized
        if (x > 0) {                 // Line 2: P-USE(x)
            result = x * 2;          // Line 3: DEF(result), C-USE(x)
        } else {
            result = x * -1;         // Line 4: DEF(result), C-USE(x)
        }
        return result;               // Line 5: C-USE(result)
    }
    
    /**
     * Multiple definitions with reuse
     * 
     * This demonstrates how variables can be redefined, creating
     * multiple def-use chains.
     * 
     * DEF-USE PAIRS for 'value':
     * - (1, 2): initial def-use pair
     * - (2, 3): redefined in if block, p-used in second if
     * - (2, 4): redefined in if block, c-used in calculation
     * - (4, 5): redefined again, used in return
     * 
     * TESTING STRATEGY:
     * To achieve all-uses coverage, we need tests that:
     * 1. Enter first if (x > 0) and second if (value > 100)
     * 2. Enter first if (x > 0) but not second if
     * 3. Don't enter first if (x ≤ 0)
     */
    public int multipleDefinitions(int x) {
        int value = 0;              // Line 1: DEF(value)
        
        if (x > 0) {                // Line 2: P-USE(x)
            value = x * 10;         // Line 2: DEF(value), C-USE(x)
            
            if (value > 100) {      // Line 3: P-USE(value)
                value = value / 2;  // Line 4: DEF(value), C-USE(value)
            }
        }
        
        return value;               // Line 5: C-USE(value)
    }
    
    /**
     * Loop with data flow
     * 
     * IMPORTANT CONCEPT: Loops create interesting data flow patterns
     * because variables are defined and used multiple times.
     * 
     * DEF-USE PAIRS for 'sum':
     * - (1, 3): initial definition, used in loop
     * - (3, 3): redefined in loop, used again in next iteration (DU-PATH!)
     * - (3, 5): defined in loop, used in return
     * 
     * DEF-USE PAIRS for 'i':
     * - (2, 2): loop variable, p-used in condition
     * - (2, 3): loop variable, c-used in sum calculation
     * 
     * LOOP TESTING CONSIDERATIONS:
     * - Test with n = 0 (loop body never executes)
     * - Test with n = 1 (loop body executes once)
     * - Test with n > 1 (loop body executes multiple times)
     * 
     * This covers different def-use paths through the loop.
     */
    public int loopDataFlow(int n) {
        int sum = 0;                           // Line 1: DEF(sum)
        for (int i = 1; i <= n; i++) {         // Line 2: DEF(i), P-USE(i)
            sum = sum + i;                     // Line 3: DEF(sum), C-USE(sum), C-USE(i)
        }
        return sum;                            // Line 4: C-USE(sum)
    }
    
    /**
     * Array data flow example
     * 
     * ARRAY CONSIDERATIONS:
     * - Each array element can be considered a separate variable
     * - Or the entire array can be considered as one variable
     * 
     * In this example:
     * - Array is defined (allocated) at line 1
     * - Individual elements defined in loop at line 3
     * - Elements used in second loop at line 6
     * 
     * DEF-USE for array[i]:
     * - (3, 6): element defined in first loop, used in second loop
     * 
     * TEST CONSIDERATION:
     * Need to test with different array sizes to ensure
     * all definition and use patterns are covered.
     */
    public int[] processArray(int size) {
        int[] array = new int[size];          // Line 1: DEF(array)
        
        for (int i = 0; i < size; i++) {      // Line 2: P-USE(size)
            array[i] = i * 2;                 // Line 3: DEF(array[i]), C-USE(i)
        }
        
        for (int i = 0; i < size; i++) {      // Line 5: P-USE(size)
            array[i] = array[i] + 1;          // Line 6: DEF(array[i]), C-USE(array[i])
        }
        
        return array;                         // Line 8: C-USE(array)
    }
    
    /**
     * Complex data flow with multiple paths
     * 
     * This method has multiple paths through it, creating
     * complex def-use relationships.
     * 
     * CHALLENGE: Draw the control flow graph and identify
     * all def-use pairs for variables a, b, and result.
     * 
     * How many test cases needed for all-uses coverage?
     */
    public int complexFlow(int x, int y) {
        int a = x;
        int b = y;
        int result;
        
        if (x > y) {
            result = a - b;
        } else if (x < y) {
            result = b - a;
        } else {
            result = a + b;
        }
        
        if (result < 0) {
            result = -result;
        }
        
        return result;
    }
    
    /**
     * Example showing def-use with object fields
     * 
     * OBJECT-ORIENTED CONSIDERATIONS:
     * - Fields are defined when assigned
     * - Fields can be used across methods
     * - This creates interprocedural data flow
     */
    private int instanceValue;
    
    public void setAndCompute(int x) {
        instanceValue = x * 2;        // DEF(instanceValue), C-USE(x)
    }
    
    public int getComputed() {
        return instanceValue;         // C-USE(instanceValue)
    }
    
    /**
     * Demonstrates potential def-use anomalies
     * 
     * DATA FLOW ANOMALIES:
     * 1. UR (Use-Redefinition): Use then redefine without reset
     * 2. DU (Define-Undefined): Define but never use
     * 3. DD (Define-Define): Define twice without use
     * 
     * This method contains a potential anomaly!
     * Can you spot it?
     */
    public int anomalyExample(int x) {
        int unused = 10;              // DEF(unused) - NEVER USED! (DU anomaly)
        int value = 5;                // DEF(value)
        value = x;                    // DEF(value) again - DD anomaly!
        return value;                 // C-USE(value)
    }
}
