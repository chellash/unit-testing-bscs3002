# Data Flow Testing

## 📋 What You'll Learn

- DEF-USE pair analysis
- Data flow coverage criteria (all-defs, all-uses)
- Combining structural and data flow testing
- Data flow anomaly detection

## 🎯 Key Concepts

All detailed theory is in the Java code files! Study:
- How data flows through programs
- Definition and use locations
- C-use vs P-use
- Def-clear paths and DU-paths

## 💻 Files in This Module

### Core Implementation
- **[DataFlowExample.java](java/DataFlowExample.java)** - Examples demonstrating all data flow concepts with complete theory
- **[DataFlowExampleTest.java](java/DataFlowExampleTest.java)** - Tests designed using data flow analysis

### Practice
- **[exercises.md](exercises.md)** - DEF-USE analysis and test design exercises

## � How to Use

1. **Read the code** - Open `DataFlowExample.java` - every method has DEF-USE pairs documented
2. **Study test design** - See how tests achieve all-uses coverage
3. **Run tests** - Execute to verify coverage
4. **Practice analysis** - Work through exercises

### Running Tests

```bash
cd data-flow/java
# Compile and run with your Java setup
# See main README for JUnit configuration
```

## ➡️ Next Steps

Explore **[Advanced Testing Techniques](../advanced/README.md)** for integration testing, logic coverage, and more!

---

**Learn by doing** - analyze the code examples and their comprehensive comments!
