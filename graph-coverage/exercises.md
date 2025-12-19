# Graph Coverage: Practice Exercises

> **Note:** Concepts explained in code. Focus on applying what you learned.

## Exercise 1: Draw Control Flow Graphs

For each code snippet, draw the CFG with labeled nodes and edges:

### 1.1 Absolute Value
```python
def absolute_value(x):
    if x < 0:
        x = -x
    return x
```

### 1.2 Max of Two
```python
def max_of_two(a, b):
    return a if a > b else b
```

### 1.3 Grade Calculator
```python
def grade(score):
    if score >= 90: return 'A'
    elif score >= 80: return 'B'
    elif score >= 70: return 'C'
    else: return 'F'
```

## Exercise 2: Calculate Coverage

Given this graph:
```
[1] → [2] → [3] / [4]
      ↓      ↓_____/
     [5]
```
Edges: (1,2), (2,3), (2,4), (3,5), (4,5)

**Test paths:** `[1,2,3,5]` and `[1,2,4,5]`

Calculate:
- Node coverage %
- Edge coverage %
- What's uncovered if only first test runs?

## Exercise 3: Design Test Cases

For triangle classifier, achieve:
```java
public String classify(int a, int b, int c) {
    if (a <= 0 || b <= 0 || c <= 0) return "Invalid";
    if (a == b && b == c) return "Equilateral";
    if (a == b || b == c || a == c) return "Isosceles";
    return "Scalene";
}
```

a) Design tests for **node coverage**
b) Design tests for **edge coverage**  
c) Minimum tests needed?

## Exercise 4: Loop Coverage

For this function, design tests covering different loop iterations:

```python
def sum_even(n):
    sum = 0
    for i in range(n):
        if i % 2 == 0:
            sum += i
    return sum
```

Test with: n=0, n=1, n>1

## Exercise 5: Analyze `SimpleCalculator`

From fundamentals module:
1. Draw CFG for `power(base, exponent)`
2. Calculate node coverage of existing tests
3. Calculate edge coverage
4. Add tests if needed for 100% edge coverage

## Exercise 6: Implement Coverage Analyzer

Extend `graph_coverage.py`:

```python
def find_prime_paths(self, max_length=10) -> List[List[int]]:
    """Find all prime paths (maximal simple paths)"""
    # TODO: Implement
```

## Exercise 7: Binary Search Analysis

```python
def binary_search(arr, target):
    left, right = 0, len(arr) - 1
    while left <= right:
        mid = (left + right) // 2
        if arr[mid] == target: return mid
        elif arr[mid] < target: left = mid + 1
        else: right = mid - 1
    return -1
```

a) Draw CFG with loop
b) Design tests for edge coverage
c) Minimum tests needed?

## Exercise 8: Coverage vs Quality

This function has a bug:
```python
def is_prime(n):
    if n < 2: return False
    for i in range(2, n):  # BUG: inefficient
        if n % i == 0: return False
    return True
```

a) Can you achieve 100% coverage without finding the bug?
b) What does this teach about coverage limitations?

---

**Next Module:** [Data Flow Testing](../data-flow/README.md)

**Key insight:** High coverage ≠ correct code. It's necessary but not sufficient!
