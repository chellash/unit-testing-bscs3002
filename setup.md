# Environment Setup Guide

## Prerequisites

This learning project requires both **Java** and **Python** environments for different weeks of the course.

## Java Setup

Java is used for: Fundamentals, Data Flow Testing, and advanced modules.

### 1. Install Java JDK

**Download Java 11 or higher:**
- [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
- [OpenJDK](https://adoptium.net/)

**Verify installation:**
```bash
java -version
javac -version
```

### 2. Install Build Tool (Choose One)

#### Option A: Maven

**Download:** [Maven Official Site](https://maven.apache.org/download.cgi)

**Verify:**
```bash
mvn -version
```

**Create `pom.xml` in project root:**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    
    <groupId>com.bscs3002</groupId>
    <artifactId>software-testing</artifactId>
    <version>1.0-SNAPSHOT</version>
   
    <properties>
        <maven.compiler.source>11</maven.compiler.source>
        <maven.compiler.target>11</maven.compiler.target>
        <junit.version>5.10.0</junit.version>
    </properties>
    
    <dependencies>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-api</artifactId>
            <version>${junit.version}</version>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-engine</artifactId>
            <version>${junit.version}</version>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```

#### Option B: Gradle

**Download:** [Gradle Official Site](https://gradle.org/install/)

**Verify:**
```bash
gradle -version
```

**Create `build.gradle`:**
```gradle
plugins {
    id 'java'
}

group 'com.bscs3002'
version '1.0-SNAPSHOT'

repositories {
    mavenCentral()
}

dependencies {
    testImplementation 'org.junit.jupiter:junit-jupiter-api:5.10.0'
    testRuntimeOnly 'org.junit.jupiter:junit-jupiter-engine:5.10.0'
}

test {
    useJUnitPlatform()
}
```

### 3. Manual JUnit Setup (No Build Tool)

**Download JUnit JAR files:**
- [JUnit 5 Console Standalone](https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/)

**Compile and run manually:**
```bash
# Compile
javac -cp ".;junit-platform-console-standalone-1.10.0.jar" fundamentals/java/*.java

# Run tests
java -jar junit-platform-console-standalone-1.10.0.jar --class-path fundamentals/java --scan-class-path
```

## Python Setup

Python is used for: Graph Coverage and advanced modules.

### 1. Install Python

**Python 3.8 or higher required**

**Download:** [Python Official Site](https://www.python.org/downloads/)

**Verify:**
```bash
python --version
# or
python3 --version
```

### 2. Create Virtual Environment (Recommended)

```bash
# Navigate to project directory
cd C:\Users\Admin\Downloads\unit-testing-bscs3002

# Create virtual environment
python -m venv venv

# Activate (Windows)
venv\Scripts\activate

# Activate (macOS/Linux)
source venv/bin/activate
```

### 3. Install Required Packages

```bash
pip install pytest z3-solver networkx matplotlib numpy
```

**Package purposes:**
- `pytest` - Testing framework
- `z3-solver` - SMT solver (for advanced topics)
- `networkx` - Graph visualization
- `matplotlib` - Plotting
- `numpy` - Numerical operations

### 4. Verify Python Setup

```bash
python -c "import pytest; print(pytest.__version__)"
python -c "import z3; print(z3.get_version_string())"
```

## IDE Setup

### Option 1: IntelliJ IDEA (Recommended for Java)

**Free Community Edition:** [JetBrains IntelliJ](https://www.jetbrains.com/idea/download/)

**Setup:**
1. Open project folder
2. Right-click on a test file → Run
3. JUnit should be auto-detected

### Option 2: Visual Studio Code

**Download:** [VS Code](https://code.visualstudio.com/)

**Extensions to install:**
1. **For Java:**
   - Extension Pack for Java (by Microsoft)
   - Test Runner for Java

2. **For Python:**
   - Python (by Microsoft)
   - Pytest (by Little Fox Team)

**Configuration:**
Create `.vscode/settings.json`:
```json
{
    "java.configuration.updateBuildConfiguration": "automatic",
    "python.testing.pytestEnabled": true,
    "python.testing.unittestEnabled": false
}
```

### Option 3: Eclipse

**Download:** [Eclipse IDE](https://www.eclipse.org/downloads/)

**Setup:**
1. File → Import → Existing Maven/Gradle Project
2. Right-click test → Run As → JUnit Test

## Running Tests

### Java Tests (with Maven)
```bash
cd C:\Users\Admin\Downloads\testing
mvn test
```

### Java Tests (with Gradle)
```bash
gradle test
```

### Python Tests
```bash
cd C:\Users\Admin\Downloads\testing
pytest graph-coverage/python/
pytest advanced/python/
pytest advanced/python/
```

## Troubleshooting

### Java Issues

**"javac not found":**
- Add Java bin directory to PATH
- Windows: `C:\Program Files\Java\jdk-11\bin`

**"JUnit not found":**
- Verify pom.xml or build.gradle is correct
- Run `mvn clean install` or `gradle build`

### Python Issues

**"pytest not found":**
```bash
pip install --upgrade pytest
```

**"Module not found" errors:**
```bash
pip install -r requirements.txt
```

(Create requirements.txt with dependencies listed)

### IDE Issues

**Tests not running in IDE:**
- Refresh/rebuild project
- Verify test runner is configured
- Check Java/Python SDK is selected

## Quick Start Verification

Run these commands to verify everything works:

```bash
# Check Java
java -version
javac -version

# Check Python
python --version
pip --version

# Check packages
pip list | findstr pytest

# Run sample test
cd fundamentals/java
# Compile and run if using manual setup
```

## Additional Tools (Optional)

### Code Coverage Tools

**For Java:**
```xml
<!-- Add to pom.xml -->
<plugin>
    <groupId>org.jacoco</groupId>
    <artifactId>jacoco-maven-plugin</artifactId>
    <version>0.8.10</version>
</plugin>
```

**For Python:**
```bash
pip install pytest-cov
pytest --cov=graph-coverage graph-coverage/python/test_*.py
```

### Mutation Testing

**For Java (Mutation Testing):**
```xml
<!-- Add to pom.xml -->
<plugin>
    <groupId>org.pitest</groupId>
    <artifactId>pitest-maven</artifactId>
    <version>1.14.2</version>
</plugin>
```

**For Python (Mutation Testing):**
```bash
pip install mutpy
```

## Getting Help

If you encounter issues:
1. Check the official documentation for your tool
2. Verify all prerequisites are installed
3. Ensure PATH variables are set correctly
4. Try running tests from command line first
5. Check IDE-specific forums for IDE issues

---

**Ready to code?** Return to [Main README](README.md) to start learning!

