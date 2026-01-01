/**
 * Problem 5: Backspace String Compare
 * 
 * Given two strings s and t, return true if they are equal when both are typed into empty text editors.
 * '#' means a backspace character.
 * 
 * Time Complexity: O(n + m)
 * Space Complexity: O(n + m)
 */

import java.util.Stack;

public class BackspaceStringCompare {
    
    /**
     * Compare two strings after processing backspace characters.
     * 
     * @param s first string
     * @param t second string
     * @return true if they are equal after processing, false otherwise
     * 
     * Approach:
     * 1. Use a stack to process each string
     * 2. For each character:
     *    - If '#': pop from stack if not empty
     *    - Otherwise: push character to stack
     * 3. Compare the final stacks
     */
    public static boolean backspaceCompare(String s, String t) {
        return processString(s).equals(processString(t));
    }
    
    /**
     * Process a string with backspace characters.
     * 
     * @param s the string to process
     * @return the processed string
     */
    private static String processString(String s) {
        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()) {
            if (c == '#') {
                // Backspace: remove last character if exists
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                // Regular character: add to stack
                stack.push(c);
            }
        }
        
        // Convert stack to string
        StringBuilder sb = new StringBuilder();
        for (char c : stack) {
            sb.append(c);
        }
        return sb.toString();
    }
    
    /**
     * Alternative two-pointer approach (O(1) space).
     */
    public static boolean backspaceCompareOptimal(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;
        
        while (i >= 0 || j >= 0) {
            i = getNextValidChar(s, i);
            j = getNextValidChar(t, j);
            
            if (i >= 0 && j >= 0 && s.charAt(i) != t.charAt(j)) {
                return false;
            }
            
            if ((i >= 0) != (j >= 0)) {
                return false;
            }
            
            i--;
            j--;
        }
        
        return true;
    }
    
    /**
     * Get the index of the next valid character (not affected by backspace).
     */
    private static int getNextValidChar(String s, int index) {
        int backspaceCount = 0;
        
        while (index >= 0) {
            if (s.charAt(index) == '#') {
                backspaceCount++;
            } else if (backspaceCount > 0) {
                backspaceCount--;
            } else {
                break;
            }
            index--;
        }
        
        return index;
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Simple backspace
        assert backspaceCompare("ab#c", "ad#c") == true : "Test 1 failed";
        System.out.println("✓ Test 1 passed: \"ab#c\" == \"ad#c\"");
        
        // Test case 2: Different results
        assert backspaceCompare("ab##", "c#d#") == true : "Test 2 failed";
        System.out.println("✓ Test 2 passed: \"ab##\" == \"c#d#\"");
        
        // Test case 3: Not equal
        assert backspaceCompare("a#c", "b") == false : "Test 3 failed";
        System.out.println("✓ Test 3 passed: \"a#c\" != \"b\"");
        
        // Test case 4: All backspaces
        assert backspaceCompare("###", "###") == true : "Test 4 failed";
        System.out.println("✓ Test 4 passed: \"###\" == \"###\"");
        
        // Test case 5: Empty strings
        assert backspaceCompare("", "") == true : "Test 5 failed";
        System.out.println("✓ Test 5 passed: \"\" == \"\"");
        
        // Test case 6: Multiple backspaces
        assert backspaceCompare("abc###", "def###") == true : "Test 6 failed";
        System.out.println("✓ Test 6 passed: \"abc###\" == \"def###\"");
        
        // Test optimal version
        assert backspaceCompareOptimal("ab#c", "ad#c") == true : "Test 7 failed";
        System.out.println("✓ Test 7 passed: Optimal version works");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
