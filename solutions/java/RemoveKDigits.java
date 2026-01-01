/**
 * Problem 10: Remove K Digits
 * 
 * Given string num representing a non-negative integer num, and an integer k,
 * return the smallest possible integer after removing k digits from num.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;

public class RemoveKDigits {
    
    /**
     * Remove k digits to form the smallest possible number.
     * 
     * @param num the number as a string
     * @param k the number of digits to remove
     * @return the smallest possible number as a string
     * 
     * Approach:
     * 1. Use a monotonic increasing stack
     * 2. For each digit:
     *    - While stack is not empty and top > current digit and k > 0:
     *      - Pop from stack and decrement k
     *    - Push current digit
     * 3. If k > 0, remove k digits from the end
     * 4. Remove leading zeros and return result
     */
    public static String removeKdigits(String num, int k) {
        Stack<Character> stack = new Stack<>();
        
        // Build monotonic increasing stack
        for (char digit : num.toCharArray()) {
            while (!stack.isEmpty() && stack.peek() > digit && k > 0) {
                stack.pop();
                k--;
            }
            stack.push(digit);
        }
        
        // If k > 0, remove k digits from the end
        while (k > 0) {
            stack.pop();
            k--;
        }
        
        // Convert stack to string
        StringBuilder sb = new StringBuilder();
        for (char c : stack) {
            sb.append(c);
        }
        
        // Remove leading zeros
        String result = sb.toString();
        int i = 0;
        while (i < result.length() - 1 && result.charAt(i) == '0') {
            i++;
        }
        
        return result.substring(i);
    }
    
    /**
     * Alternative implementation using StringBuilder.
     */
    public static String removeKdigitsAlternative(String num, int k) {
        StringBuilder sb = new StringBuilder();
        
        for (char digit : num.toCharArray()) {
            while (sb.length() > 0 && sb.charAt(sb.length() - 1) > digit && k > 0) {
                sb.deleteCharAt(sb.length() - 1);
                k--;
            }
            sb.append(digit);
        }
        
        // Remove remaining k digits from the end
        while (k > 0) {
            sb.deleteCharAt(sb.length() - 1);
            k--;
        }
        
        // Remove leading zeros
        int i = 0;
        while (i < sb.length() - 1 && sb.charAt(i) == '0') {
            i++;
        }
        
        return sb.substring(i);
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Remove one digit
        assert removeKdigits("1432219", 3).equals("1219") : "Test 1 failed";
        System.out.println("✓ Test 1 passed: \"1432219\" remove 3 = \"1219\"");
        
        // Test case 2: Remove all digits
        assert removeKdigits("10", 2).equals("0") : "Test 2 failed";
        System.out.println("✓ Test 2 passed: \"10\" remove 2 = \"0\"");
        
        // Test case 3: Already smallest
        assert removeKdigits("10200", 1).equals("200") : "Test 3 failed";
        System.out.println("✓ Test 3 passed: \"10200\" remove 1 = \"200\"");
        
        // Test case 4: Leading zeros
        assert removeKdigits("112", 1).equals("11") : "Test 4 failed";
        System.out.println("✓ Test 4 passed: \"112\" remove 1 = \"11\"");
        
        // Test case 5: Single digit
        assert removeKdigits("9", 1).equals("0") : "Test 5 failed";
        System.out.println("✓ Test 5 passed: \"9\" remove 1 = \"0\"");
        
        // Test case 6: Descending digits
        assert removeKdigits("9876543210", 3).equals("6543210") : "Test 6 failed";
        System.out.println("✓ Test 6 passed: \"9876543210\" remove 3 = \"6543210\"");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
