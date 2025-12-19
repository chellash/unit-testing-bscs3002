# Quick Start Guide

## Getting Started

Welcome to BSCS3002 Software Testing! Here's how to begin:

### 1. Environment Setup (15 minutes)

```bash
# Check Java
java -version
# If not installed, see setup.md

# Check Python
python --version
# If not installed, see setup.md

# Install Python packages
pip install pytest z3-solver networkx matplotlib
```

**Full setup instructions:** [setup.md](setup.md)

### 2. Start Learning (Fundamentals)

```bash
# Navigate to Fundamentals
cd fundamentals

# Read the theory
# Open fundamentals/README.md

# Study the examples
# Open fundamentals/java/SimpleCalculator.java
# Open fundamentals/java/SimpleCalculatorTest.java

# Run the tests  
# (see setup.md for running tests with your IDE or build tool)
```

### 3. Practice (Fundamentals Exercises)

```bash
# Work through exercises
# Open fundamentals/exercises.md

# Create your own test class
# Try the StringUtilities exercise
```

### 4. Progress Through Modules

- **Fundamentals:** Testing basics & JUnit
- **Graph Coverage:** Graph coverage criteria (Python)  
- **Data Flow:** Data flow testing (Java)
- **Advanced:** Advanced techniques (coming soon - focus on fundamentals first!)

## Learning Path

###Option A: Deep Dive (Recommended)
1. Read full README for each module
2. Study all code examples thoroughly
3. Complete all exercises
4. Create additional practice problems
5. Move to next module when confident

### Option B: Quick Overview
1. Skim README for concepts
2. Run provided code examples
3. Complete selected exercises
4. Move forward, circle back as needed

### Option C: Project-Based
1. Jump to exercises
2. Refer to README when stuck
3. Study examples for clarification  
4. Learn concepts through practice

## Key Files Structure

```
testing/
├── README.md (you should have read this!)
├── setup.md (environment setup)
├── references.md (books & resources)
│
├── fundamentals/ (START HERE)
│   ├── README.md (theory)
│   ├── java/
│   │   ├── SimpleCalculator.java
│   │   └── SimpleCalculatorTest.java
│   └── exercises.md (practice)
│
├── graph-coverage/ (graph coverage)
│   ├── README.md
│   ├── python/
│   │   ├── graph_coverage.py
│   │   └── test_graph_coverage.py
│   └── exercises.md
│
└── data-flow/ (data flow)
    ├── README.md
    ├── java/
    │   ├── DataFlowExample.java
    │   └── DataFlowExampleTest.java
    └── exercises.md
```

## Tips for Success

✅ **DO:**
- Write code daily (even 15 minutes)
- Run and modify examples
- Complete exercises before checking solutions
- Ask questions (research online)
- Take notes in code comments

❌ **DON'T:**
- Skip modules (they build on each other)
- Just read without coding
- Copy-paste without understanding
- Rush through exercises

## Getting Unstuck

**If code won't compile/run:**
1. Check [setup.md](setup.md)
2. Verify Java/Python version
3. Check IDE configuration
4. Try from command line

**If concepts are unclear:**
1. Re-read relevant README section
2. Study code comments (theory is in there!)
3. Try a simpler example
4. Check [references.md](references.md)

**If exercises are too hard:**
1. Review theory in README
2. Study provided test examples
3. Start with easier exercises
4. Break problems into smaller parts

## Time Commitment

- **Per module:** 8-12 hours
- **Theory:** 2-3 hours
- **Examples:** 2-3 hours
- **Exercises:** 4-6 hours

**Total course:** ~100 hours for complete mastery

## What You'll Build

By the end, you'll have:
- ✅ Comprehensive test suites
- ✅ Understanding of testing theory
- ✅ Practical testing skills
- ✅ Portfolio of tested code
- ✅ Foundation for advanced SE topics

## Next Steps

1. ✅ You've read this quick start
2. → Open [fundamentals/README.md](fundamentals/README.md)
3. → Study `SimpleCalculator.java`
4. → Run `SimpleCalculatorTest.java`
5. → Start exercises!

---

**Ready?** Let's start testing! 🚀

Head to **[Fundamentals: Introduction to Software Testing](fundamentals/README.md)**

