/**
 * Problem 8: Basic Calculator II
 * 
 * Given a string s which represents an expression, evaluate this expression and return its value.
 * Supports +, -, *, /
 * 
 * Time Complexity: O(n)\n * Space Complexity: O(n)
 */

import java.util.Stack;

public class BasicCalculatorII {
    
    /**
     * Calculate the result of an expression with operator precedence.
     * 
     * @param s the expression string
     * @return the result
     * 
     * Approach:
     * 1. Use a stack to handle operator precedence
     * 2. Track current number and last operator
     * 3. For +/-: push number to stack
     * 4. For *//: immediately apply to top of stack
     * 5. Sum all numbers in stack at the end
     */
    public static int calculate(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        Stack<Integer> stack = new Stack<>();
        int num = 0;
        char operation = '+';
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }
            
            // Process when we hit an operator or end of string
            // Skip spaces
            if (!Character.isDigit(c) && c != ' ' || i == s.length() - 1) {
                if (operation == '+') {
                    stack.push(num);
                } else if (operation == '-') {
                    stack.push(-num);
                } else if (operation == '*') {
                    stack.push(stack.pop() * num);
                } else if (operation == '/') {
                    // Integer division truncates towards zero
                    stack.push(stack.pop() / num);
                }
                
                if (!Character.isDigit(c) && c != ' ') {
                    operation = c;
                }
                num = 0;
            }
        }
        
        // Sum all numbers in stack
        int result = 0;
        while (!stack.isEmpty()) {
            result += stack.pop();
        }
        return result;
    }
    
    /**
     * Alternative implementation with explicit operator handling.
     */
    public static int calculateAlternative(String s) {
        Stack<Integer> stack = new Stack<>();
        int num = 0;
        char lastOp = '+';
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }
            
            // Check if we should process the number
            if (c == '+' || c == '-' || c == '*' || c == '/' || i == s.length() - 1) {
                processNumber(stack, num, lastOp);
                
                if (c != ' ' && !Character.isDigit(c)) {
                    lastOp = c;
                }
                num = 0;
            }
        }
        
        int result = 0;
        while (!stack.isEmpty()) {
            result += stack.pop();
        }
        return result;
    }
    
    /**
     * Helper method to process a number with the last operator.
     */
    private static void processNumber(Stack<Integer> stack, int num, char op) {
        switch (op) {
            case '+':
                stack.push(num);
                break;
            case '-':
                stack.push(-num);
                break;
            case '*':
                stack.push(stack.pop() * num);
                break;
            case '/':
                stack.push(stack.pop() / num);
                break;
        }
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Simple multiplication
        assert calculate("3+2*2") == 7 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: \"3+2*2\" = 7");
        
        // Test case 2: With spaces
        assert calculate(" 3/2 ") == 1 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: \" 3/2 \" = 1");
        
        // Test case 3: Complex expression
        assert calculate(" 3+5 / 2 ") == 5 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: \" 3+5 / 2 \" = 5");
        
        // Test case 4: Multiple operations
        assert calculate("2*3*4") == 24 : "Test 4 failed";
        System.out.println("✓ Test 4 passed: \"2*3*4\" = 24");
        
        // Test case 5: Division
        assert calculate("10/2") == 5 : "Test 5 failed";
        System.out.println("✓ Test 5 passed: \"10/2\" = 5");
        
        // Test case 6: Mixed operations
        assert calculate("1+2*3-4/2") == 5 : "Test 6 failed";
        System.out.println("✓ Test 6 passed: \"1+2*3-4/2\" = 5");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
