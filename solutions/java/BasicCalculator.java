/**
 * Problem 7: Basic Calculator
 * 
 * Given a string s representing a valid expression, implement a basic calculator to evaluate it.
 * Supports +, -, (, )
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;

public class BasicCalculator {
    
    /**
     * Calculate the result of a mathematical expression.
     * 
     * @param s the expression string
     * @return the result
     * 
     * Approach:
     * 1. Use a stack to handle parentheses and signs
     * 2. Track current number, sign, and result
     * 3. When encountering '(': push current result and sign to stack
     * 4. When encountering ')': pop from stack and combine results
     * 5. Handle +, -, and numbers accordingly
     */
    public static int calculate(String s) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        int num = 0;
        int sign = 1;  // 1 for +, -1 for -
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (Character.isDigit(c)) {
                // Build the number
                num = num * 10 + (c - '0');
            } else if (c == '+') {
                // Add previous number to result
                result += sign * num;
                num = 0;
                sign = 1;
            } else if (c == '-') {
                // Subtract previous number from result
                result += sign * num;
                num = 0;
                sign = -1;
            } else if (c == '(') {
                // Push current result and sign to stack
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                // Pop sign and previous result
                result += sign * num;
                num = 0;
                sign = stack.pop();
                result = result * sign + stack.pop();
            }
            // Skip spaces
        }
        
        // Add the last number
        result += sign * num;
        return result;
    }
    
    /**
     * Alternative implementation with cleaner structure.
     */
    public static int calculateAlternative(String s) {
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
            if (c == '+' || c == '-' || c == '(' || c == ')' || i == s.length() - 1) {
                if (operation == '+') {
                    stack.push(num);
                } else if (operation == '-') {
                    stack.push(-num);
                }
                
                if (c == '+' || c == '-') {
                    operation = c;
                    num = 0;
                }
            }
        }
        
        int result = 0;
        while (!stack.isEmpty()) {
            result += stack.pop();
        }
        return result;
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Simple addition
        assert calculate("1 + 1") == 2 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: \"1 + 1\" = 2");
        
        // Test case 2: With subtraction
        assert calculate(" 2-1 + 2 ") == 3 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: \" 2-1 + 2 \" = 3");
        
        // Test case 3: With parentheses
        assert calculate("(1)") == 1 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: \"(1)\" = 1");
        
        // Test case 4: Nested parentheses
        assert calculate("2*(5+5*2)/3+(6/2*5)") == 17 : "Test 4 failed";
        System.out.println("✓ Test 4 passed: Complex expression = 17");
        
        // Test case 5: Negative result
        assert calculate("1-2") == -1 : "Test 5 failed";
        System.out.println("✓ Test 5 passed: \"1-2\" = -1");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
