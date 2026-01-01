/**
 * Problem 15: Remove Duplicate Letters
 * 
 * Given a string s, remove duplicate letters so that every letter appears once and only once.
 * You must return the smallest lexicographical order among all possible results.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1) - at most 26 characters
 */

import java.util.Stack;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateLetters {
    
    /**
     * Remove duplicate letters to get smallest lexicographical order.
     * 
     * @param s the input string
     * @return the result string with duplicates removed
     * 
     * Approach:
     * 1. Count frequency of each character
     * 2. Use a stack to build result and a set to track characters in stack
     * 3. For each character:
     *    - Decrement its count
     *    - If already in result, skip
     *    - While stack is not empty and top > current and top appears later:
     *      - Pop from stack and remove from set
     *    - Push current character
     * 4. Return the result
     */
    public static String removeDuplicates(String s) {
        // Count frequency of each character
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        
        // Track which characters are in the result
        Set<Character> inStack = new HashSet<>();
        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()) {
            // Decrement count
            count[c - 'a']--;
            
            // If already in result, skip
            if (inStack.contains(c)) {
                continue;
            }
            
            // Remove characters that are greater and appear later
            while (!stack.isEmpty() && stack.peek() > c && count[stack.peek() - 'a'] > 0) {
                char removed = stack.pop();
                inStack.remove(removed);
            }
            
            // Add current character
            stack.push(c);
            inStack.add(c);
        }
        
        // Convert stack to string
        StringBuilder sb = new StringBuilder();
        for (char c : stack) {
            sb.append(c);
        }
        return sb.toString();
    }
    
    /**
     * Alternative implementation using StringBuilder.
     */
    public static String removeDuplicatesAlternative(String s) {
        int[] count = new int[26];
        boolean[] inStack = new boolean[26];
        
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        
        StringBuilder sb = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            count[c - 'a']--;
            
            if (inStack[c - 'a']) {
                continue;
            }
            
            while (sb.length() > 0 && sb.charAt(sb.length() - 1) > c && 
                   count[sb.charAt(sb.length() - 1) - 'a'] > 0) {
                char removed = sb.charAt(sb.length() - 1);
                sb.deleteCharAt(sb.length() - 1);
                inStack[removed - 'a'] = false;
            }
            
            sb.append(c);
            inStack[c - 'a'] = true;
        }
        
        return sb.toString();
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Basic example
        assert removeDuplicates("bcabc").equals("abc") : "Test 1 failed";
        System.out.println("✓ Test 1 passed: \"bcabc\" = \"abc\"");
        
        // Test case 2: Already sorted
        assert removeDuplicates("cbaacabcb").equals("acb") : "Test 2 failed";
        System.out.println("✓ Test 2 passed: \"cbaacabcb\" = \"acb\"");
        
        // Test case 3: Single character
        assert removeDuplicates("a").equals("a") : "Test 3 failed";
        System.out.println("✓ Test 3 passed: \"a\" = \"a\"");
        
        // Test case 4: All same character
        assert removeDuplicates("aaaa").equals("a") : "Test 4 failed";
        System.out.println("✓ Test 4 passed: \"aaaa\" = \"a\"");
        
        // Test case 5: Reverse order
        assert removeDuplicates("dcba").equals("dcba") : "Test 5 failed";
        System.out.println("✓ Test 5 passed: \"dcba\" = \"dcba\"");
        
        // Test case 6: Complex case
        assert removeDuplicates("ecbacba").equals("eacb") : "Test 6 failed";
        System.out.println("✓ Test 6 passed: \"ecbacba\" = \"eacb\"");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
