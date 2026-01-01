/**
 * Problem 1: Valid Parentheses
 * 
 * Time Complexity: O(n) - single pass through the string
 * Space Complexity: O(n) - stack can contain up to n/2 characters
 */

import java.util.Stack;
import java.util.HashMap;
import java.util.Map;

public class ValidParentheses {
    
    /**
     * Determine if a string containing parentheses is valid.
     * 
     * @param s String containing only '(', ')', '{', '}', '[', ']'
     * @return true if the string is valid, false otherwise
     * 
     * Approach:
     * 1. Use a stack to track opening brackets
     * 2. For each character:
     *    - If opening bracket: push to stack
     *    - If closing bracket: check if it matches top of stack
     * 3. String is valid if stack is empty at the end
     */
    public static boolean isValid(String s) {
        // Mapping of closing brackets to opening brackets
        Map<Character, Character> bracketMap = new HashMap<>();
        bracketMap.put(')', '(');
        bracketMap.put('}', '{');
        bracketMap.put(']', '[');
        
        // Stack to store opening brackets
        Stack<Character> stack = new Stack<>();
        
        // Process each character
        for (char c : s.toCharArray()) {
            if (bracketMap.containsKey(c)) {
                // It's a closing bracket
                // Check if stack is empty or top doesn't match
                if (stack.isEmpty() || stack.peek() != bracketMap.get(c)) {
                    return false;
                }
                // Pop the matching opening bracket
                stack.pop();
            } else {
                // It's an opening bracket, push to stack
                stack.push(c);
            }
        }
        
        // Valid only if stack is empty (all brackets matched)
        return stack.isEmpty();
    }
    
    /**
     * Alternative implementation using explicit opening bracket check.
     */
    public static boolean isValidAlternative(String s) {
        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                // Opening bracket
                stack.push(c);
            } else {
                // Closing bracket
                if (stack.isEmpty()) {
                    return false;
                }
                
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        
        return stack.isEmpty();
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Valid simple parentheses
        assert isValid("()") == true : "Test 1 failed";
        System.out.println("✓ Test 1 passed: \"()\" is valid");
        
        // Test case 2: Valid mixed brackets
        assert isValid("()[]{}") == true : "Test 2 failed";
        System.out.println("✓ Test 2 passed: \"()[]{}\" is valid");
        
        // Test case 3: Invalid - mismatched brackets
        assert isValid("(]") == false : "Test 3 failed";
        System.out.println("✓ Test 3 passed: \"(]\" is invalid");
        
        // Test case 4: Invalid - wrong order
        assert isValid("([)]") == false : "Test 4 failed";
        System.out.println("✓ Test 4 passed: \"([)]\" is invalid");
        
        // Test case 5: Valid nested brackets
        assert isValid("{[]}") == true : "Test 5 failed";
        System.out.println("✓ Test 5 passed: \"{[]}\" is valid");
        
        // Edge case 1: Empty string
        assert isValid("") == true : "Edge case 1 failed";
        System.out.println("✓ Edge case 1 passed: \"\" is valid");
        
        // Edge case 2: Only closing bracket
        assert isValid(")") == false : "Edge case 2 failed";
        System.out.println("✓ Edge case 2 passed: \")\" is invalid");
        
        // Edge case 3: Only opening bracket
        assert isValid("(") == false : "Edge case 3 failed";
        System.out.println("✓ Edge case 3 passed: \"(\" is invalid");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
