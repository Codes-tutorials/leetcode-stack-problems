/**
 * Problem 6: Evaluate Reverse Polish Notation
 * 
 * Evaluate the value of an arithmetic expression in Reverse Polish Notation.
 * Valid operators are +, -, *, /. Each operand may be an integer or another expression.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;

public class EvaluateReversePolishNotation {
    
    /**
     * Evaluate an expression in Reverse Polish Notation.
     * 
     * @param tokens array of tokens (numbers and operators)
     * @return the result of the evaluation
     * 
     * Approach:
     * 1. Use a stack to store operands
     * 2. For each token:
     *    - If number: push to stack
     *    - If operator: pop two operands, apply operator, push result
     * 3. Final result is the only element in stack
     */
    public static int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        
        for (String token : tokens) {
            if (isOperator(token)) {
                // Pop two operands (order matters for - and /)
                int b = stack.pop();
                int a = stack.pop();
                int result = applyOperator(a, b, token);
                stack.push(result);
            } else {
                // It's a number
                stack.push(Integer.parseInt(token));
            }
        }
        
        return stack.peek();
    }
    
    /**
     * Check if a token is an operator.
     */
    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || 
               token.equals("*") || token.equals("/");
    }
    
    /**
     * Apply an operator to two operands.
     */
    private static int applyOperator(int a, int b, String op) {
        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                return a / b;  // Integer division truncates towards zero
            default:
                return 0;
        }
    }
    
    /**
     * Alternative implementation using switch with character.
     */
    public static int evalRPNAlternative(String[] tokens) {
        Stack<Long> stack = new Stack<>();
        
        for (String token : tokens) {
            if (token.length() > 1 || Character.isDigit(token.charAt(0))) {
                stack.push(Long.parseLong(token));
            } else {
                long b = stack.pop();
                long a = stack.pop();
                
                switch (token.charAt(0)) {
                    case '+':
                        stack.push(a + b);
                        break;
                    case '-':
                        stack.push(a - b);
                        break;
                    case '*':
                        stack.push(a * b);
                        break;
                    case '/':
                        stack.push(a / b);
                        break;
                }
            }
        }
        
        return stack.pop().intValue();
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Simple addition
        String[] tokens1 = {"2", "1", "+", "3", "*"};
        assert evalRPN(tokens1) == 9 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: [2,1,+,3,*] = 9");
        
        // Test case 2: Division
        String[] tokens2 = {"4", "13", "5", "/", "+"};
        assert evalRPN(tokens2) == 6 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: [4,13,5,/,+] = 6");
        
        // Test case 3: Negative numbers
        String[] tokens3 = {"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"};
        assert evalRPN(tokens3) == 22 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: Complex expression = 22");
        
        // Test case 4: Single number
        String[] tokens4 = {"42"};
        assert evalRPN(tokens4) == 42 : "Test 4 failed";
        System.out.println("✓ Test 4 passed: [42] = 42");
        
        // Test case 5: Subtraction
        String[] tokens5 = {"5", "3", "-"};
        assert evalRPN(tokens5) == 2 : "Test 5 failed";
        System.out.println("✓ Test 5 passed: [5,3,-] = 2");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
