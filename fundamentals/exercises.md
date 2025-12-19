# Fundamentals: Practice Exercises

> **Note:** Theory is in the code files. These exercises focus on hands-on practice.

## Exercise 1: Build a String Utilities Class

Create `StringUtilities` with these methods and write comprehensive tests:

```java
public class StringUtilities {
    public boolean isEmpty(String str)      // null or empty
    public String reverse(String str)       // reverse string
    public int countVowels(String str)      // count a,e,i,o,u
    public boolean isPalindrome(String str) // check palindrome
}
```

**Test coverage needed:**
- Normal cases, edge cases (null, empty, single char)
- Case sensitivity for vowels and palindromes
- At least 3 tests per method

## Exercise 2: Date Validator Challenge

Implement and test:

```java
public class DateValidator {
    public boolean isValidDate(int day, int month, int year)
    public int getDaysInMonth(int month, int year)
}
```

**Requirements:**
- Handle month lengths (30/31 days)
- Leap years: divisible by 4, except centuries unless divisible by 400
- Test: valid dates, invalid dates, leap years (2024, 2000 is leap; 2023, 1900 is not)

## Exercise 3: Test-Driven Development (TDD)

**Implement GCD calculator using TDD:**

1. Write tests FIRST for: `gcd(12,8)→4`, `gcd(17,13)→1`, `gcd(100,50)→50`, `gcd(0,5)→5`, `gcd(0,0)→exception`
2. Watch tests fail
3. Implement to make them pass
4. Refactor

## Exercise 4: Temperature Converter

Build with tests:
- Convert between Celsius, Fahrenheit, Kelvin
- Handle edge cases (absolute zero: -273.15°C)
- Test boundary values

## Exercise 5: Password Validator

Create validator that checks:
- Minimum 8 characters
- Contains uppercase, lowercase, digit, special char
- No common passwords

Write tests for all rules.

## Exercise 6: Stack Implementation

Implement and test:
```java
public class Stack<T> {
    void push(T item)
    T pop()
    T peek()
    boolean isEmpty()
}
```

Test overflow, underflow, normal operations.

## Exercise 7: Find the Bug

Debug this code by writing tests:

```java
public int findMax(int[] numbers) {
    int max; // BUG: not initialized!
    for (int num : numbers) {
        if (num > max) max = num;
    }
    return max;
}
```

Will your tests catch the bug? How?

## Exercise 8: Analyze Your Coverage

Take your `SimpleCalculator` tests from this module:
1. Calculate what % of methods you tested
2. Calculate what % of code paths
3. Add tests for any missing coverage
4. Verify all edge cases covered

---

**Next Module:** [Graph Coverage](../graph-coverage/README.md)

**Remember:** Write tests first, then implement!
