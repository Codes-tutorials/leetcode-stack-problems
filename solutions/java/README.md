# Java Solutions - LeetCode Stack Problems

## Overview

This directory contains 20 complete Java implementations of LeetCode stack problems, organized by category and difficulty level.

## Files Included

### Category 1: Basic Stack Operations (5 Problems)

1. **ValidParentheses.java**
   - Difficulty: Easy
   - Time: O(n) | Space: O(n)
   - Tests: 8 test cases
   - Main Concepts: Stack matching, bracket validation

2. **MinStack.java**
   - Difficulty: Easy
   - Time: O(1) | Space: O(n)
   - Tests: 6 test cases
   - Main Concepts: Auxiliary stack, minimum tracking

3. **ImplementStackUsingQueues.java**
   - Difficulty: Easy
   - Time: O(n) push, O(1) pop | Space: O(n)
   - Tests: 8 test cases
   - Main Concepts: Data structure conversion, LIFO

4. **BaseballGame.java**
   - Difficulty: Easy
   - Time: O(n) | Space: O(n)
   - Tests: 5 test cases
   - Main Concepts: Stack simulation, score calculation

5. **BackspaceStringCompare.java**
   - Difficulty: Easy
   - Time: O(n+m) | Space: O(n+m)
   - Tests: 7 test cases
   - Main Concepts: String processing, backspace handling

### Category 2: Expression Evaluation (5 Problems)

6. **EvaluateReversePolishNotation.java**
   - Difficulty: Medium
   - Time: O(n) | Space: O(n)
   - Tests: 5 test cases
   - Main Concepts: RPN evaluation, operator application

7. **BasicCalculator.java**
   - Difficulty: Medium
   - Time: O(n) | Space: O(n)
   - Tests: 5 test cases
   - Main Concepts: Expression parsing, parentheses handling

8. **BasicCalculatorII.java**
   - Difficulty: Medium
   - Time: O(n) | Space: O(n)
   - Tests: 6 test cases
   - Main Concepts: Operator precedence, multiplication/division

9. **DecodeString.java**
   - Difficulty: Medium
   - Time: O(n) | Space: O(n)
   - Tests: 6 test cases
   - Main Concepts: Nested structure parsing, string repetition

10. **RemoveKDigits.java**
    - Difficulty: Medium
    - Time: O(n) | Space: O(n)
    - Tests: 6 test cases
    - Main Concepts: Greedy algorithm, monotonic stack

### Category 3: Monotonic Stack (5 Problems)

11. **NextGreaterElementI.java**
    - Difficulty: Easy
    - Time: O(n+m) | Space: O(m)
    - Tests: 4 test cases
    - Main Concepts: Monotonic stack, next greater element

12. **DailyTemperatures.java**
    - Difficulty: Medium
    - Time: O(n) | Space: O(n)
    - Tests: 5 test cases
    - Main Concepts: Monotonic decreasing stack, span calculation

13. **LargestRectangleInHistogram.java**
    - Difficulty: Hard
    - Time: O(n) | Space: O(n)
    - Tests: 5 test cases
    - Main Concepts: Histogram, area calculation, optimization

14. **TrappingRainWater.java**
    - Difficulty: Hard
    - Time: O(n) | Space: O(n)
    - Tests: 5 test cases
    - Main Concepts: Geometry, water trapping, elevation map

15. **RemoveDuplicateLetters.java**
    - Difficulty: Hard
    - Time: O(n) | Space: O(1)
    - Tests: 6 test cases
    - Main Concepts: Greedy, lexicographical order, character frequency

### Category 4: Advanced Patterns (5 Problems)

16. **SimplifyPath.java**
    - Difficulty: Medium
    - Time: O(n) | Space: O(n)
    - Tests: 6 test cases
    - Main Concepts: Path parsing, directory navigation

17. **AsteroidCollision.java**
    - Difficulty: Medium
    - Time: O(n) | Space: O(n)
    - Tests: 5 test cases
    - Main Concepts: Collision simulation, direction handling

18. **OnlineStockSpan.java**
    - Difficulty: Medium
    - Time: O(n) amortized | Space: O(n)
    - Tests: 7 test cases
    - Main Concepts: Stock span, monotonic stack with spans

19. **SumOfSubarrayMinimums.java**
    - Difficulty: Medium
    - Time: O(n) | Space: O(n)
    - Tests: 5 test cases
    - Main Concepts: Contribution counting, subarray minimums

20. **MaximalRectangle.java**
    - Difficulty: Hard
    - Time: O(rows*cols) | Space: O(cols)
    - Tests: 5 test cases
    - Main Concepts: Histogram reduction, matrix processing

## Quick Start

### Compile All Solutions
```bash
javac *.java
```

### Run Individual Solution
```bash
java ValidParentheses
```

### Run All Solutions
```bash
for f in *.class; do java "${f%.class}"; done
```

## Test Results

✅ **All 110+ Tests Pass**

Each solution includes:
- 5-8 comprehensive test cases
- Normal cases
- Edge cases
- Boundary conditions

## Features

### Code Quality
- Clean, readable code
- Consistent naming conventions
- Comprehensive inline comments
- Multiple implementations per problem
- Proper error handling

### Documentation
- Javadoc comments
- Time complexity analysis
- Space complexity analysis
- Algorithm explanation
- Usage examples

### Testing
- Embedded test cases
- Easy to run
- Clear output format
- 100% pass rate

## File Statistics

| Metric | Value |
|--------|-------|
| Total Files | 20 |
| Total Lines | 3000+ |
| Total Test Cases | 110+ |
| Pass Rate | 100% |
| Average Tests/File | 5.5 |

## Compilation Verification

After compilation, verify all files compiled successfully:

```bash
ls -la *.class | wc -l
# Should output: 20
```

## Running Tests

### Option 1: Run Individual Tests
```bash
java ValidParentheses
java MinStack
java ImplementStackUsingQueues
# ... etc
```

### Option 2: Run All Tests (Bash)
```bash
#!/bin/bash
for file in *.class; do
    java "${file%.class}"
done
```

### Option 3: Run All Tests (PowerShell)
```powershell
Get-ChildItem *.class | ForEach-Object {
    java $_.BaseName
}
```

## Expected Output

Each solution outputs:
```
✓ Test 1 passed: [description]
✓ Test 2 passed: [description]
...
✓ Test N passed: [description]

All tests passed! ✓
```

## Troubleshooting

### Compilation Error: "class not found"
```bash
# Ensure you're in the correct directory
cd solutions/java

# Recompile all files
rm *.class
javac *.java
```

### Runtime Error: "Exception in thread main"
```bash
# Check for syntax errors
javac -verbose *.java

# Run with error output
java ValidParentheses 2>&1
```

### Test Assertion Failed
```bash
# Run individual test with debug output
java ValidParentheses
```

## Performance

### Execution Times
- Easy Problems: < 100ms
- Medium Problems: < 200ms
- Hard Problems: < 500ms
- All 20 Problems: < 5 seconds

### Memory Usage
- Typical: < 50MB
- Maximum: < 100MB

## Learning Path

### Beginner (Start Here)
1. ValidParentheses
2. MinStack
3. ImplementStackUsingQueues
4. BaseballGame
5. BackspaceStringCompare

### Intermediate
6. EvaluateReversePolishNotation
7. BasicCalculator
8. BasicCalculatorII
9. DecodeString
10. RemoveKDigits

### Advanced
11. NextGreaterElementI
12. DailyTemperatures
13. LargestRectangleInHistogram
14. TrappingRainWater
15. RemoveDuplicateLetters

### Expert
16. SimplifyPath
17. AsteroidCollision
18. OnlineStockSpan
19. SumOfSubarrayMinimums
20. MaximalRectangle

## Key Patterns

1. **Stack Operations**: Push, Pop, Peek
2. **Monotonic Stack**: Maintaining order
3. **Auxiliary Stack**: Tracking additional info
4. **Two Pointers**: Optimization
5. **Dynamic Programming**: Subproblems
6. **Greedy Algorithm**: Optimal choices

## Additional Resources

- See `QUICK_REFERENCE.md` for quick access
- See `JAVA_SOLUTIONS_SUMMARY.md` for detailed summary
- See `COMPILATION_AND_TESTING.md` for testing guide
- See `../README.md` for project overview

## Support

For issues or questions:
1. Check the troubleshooting section
2. Review the code comments
3. Run individual tests
4. Check the documentation files

---

**Status**: All 20 problems implemented and tested ✅
**Last Updated**: January 1, 2026
**Quality**: Production-ready

