# Data Flow Testing: Practice Exercises

> **Note:** DEF-USE theory is in `DataFlowExample.java`. Practice analysis here.

## Exercise 1: Identify DEF-USE Pairs

For each snippet, list all DEF-USE pairs:

### 1.1
```java
public int calculate(int x) {
    int y = x + 5;
    int z = y * 2;
    return z;
}
```

### 1.2
```java
public int process(int a, int b) {
    int result;
    if (a > b) result = a - b;
    else result = b - a;
    result = result * 2;
    return result;
}
```

## Exercise 2: All-Uses Coverage

Design minimal test suite for all-uses coverage:

```java
public String calculateGrade(int score) {
    String grade;
    if (score >= 90) grade = "A";
    else if (score >= 80) grade = "B";
    else if (score >= 70) grade = "C";
    else grade = "F";
    return grade;
}
```

How many tests needed? Why?

## Exercise 3: Find Data Flow Anomalies

Identify anomalies (DU, UD, DD):

```java
public int suspicious(int x) {
    int a = 10;
    int b = 20;
    int c;
    a = 30;        // DD anomaly?
    if (x > 0) c = a + b;
    return c;      // UD anomaly?
}
```

## Exercise 4: Loop Data Flow

```java
public int sumEven(int n) {
    int sum = 0;
    for (int i = 0; i < n; i++) {
        if (i % 2 == 0) sum += i;
    }
    return sum;
}
```

a) List DEF-USE pairs for `sum` and `i`
b) Design tests for all-uses coverage
c) How many loop iterations to test?

## Exercise 5: Analyze Factorial

From fundamentals `SimpleCalculator.factorial(int n)`:

1. Perform complete DEF-USE analysis
2. Draw data flow graph
3. Calculate current test coverage
4. Design tests for all-uses

## Exercise 6: Search Algorithm

```java
public int linearSearch(int[] arr, int target) {
    int index = -1;
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) {
            index = i;
            break;
        }
    }
    return index;
}
```

a) DEF-USE pairs for `index`
b) Found vs not found scenarios
c) Tests for all-uses coverage

## Exercise 7: Calculator with Memory

```java
class Calculator {
    private int memory = 0;
    
    public void store(int value) { memory = value; }
    public int recall() { return memory; }
    public int addToMemory(int value) {
        memory = memory + value;
        return memory;
    }
}
```

a) Interprocedural DEF-USE pairs for `memory`
b) Design tests covering all uses

## Exercise 8: Exception Flow

```java
public int safeDivide(int a, int b) {
    int result = 0;
    try {
        result = a / b;
    } catch (ArithmeticException e) {
        result = 0;
    }
    return result;
}
```

How many definitions of `result`? Design all-uses tests.

## Exercise 9: Nested Loops

```java
public int[][] createMatrix(int rows, int cols) {
    int[][] matrix = new int[rows][cols];
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            matrix[i][j] = i * cols + j;
        }
    }
    return matrix;
}
```

Analyze data flow for nested structures.

## Exercise 10: Real Bug

```java
public int findMax(int[] numbers) {
    int max;  // Not initialized!
    for (int num : numbers) {
        if (num > max) max = num;
    }
    return max;
}
```

a) What's the data flow anomaly?
b) Would all-uses coverage catch it?
c) Fix and retest

---

**Next Module:** [Advanced Techniques](../advanced/README.md)

**Key lesson:** Data flow analysis finds usage errors that structural coverage misses!
