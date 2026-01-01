/**
 * Problem 9: Decode String\n * 
 * Given an encoded string, return its decoded string.
 * The encoding rule is: k[encoded_string], where the encoded_string inside the square brackets is being repeated exactly k times.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;

public class DecodeString {
    
    /**
     * Decode a string with nested encoding patterns.
     * 
     * @param s the encoded string
     * @return the decoded string
     * 
     * Approach:
     * 1. Use a stack to handle nested brackets
     * 2. Track current string and current number
     * 3. When encountering '[': push current string and number to stack
     * 4. When encountering ']': pop and repeat the string
     * 5. Build the result character by character
     */
    public static String decodeString(String s) {
        Stack<Integer> numStack = new Stack<>();
        Stack<StringBuilder> strStack = new Stack<>();
        StringBuilder currentStr = new StringBuilder();
        int currentNum = 0;
        
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                // Build the number
                currentNum = currentNum * 10 + (c - '0');
            } else if (c == '[') {
                // Push current state to stacks
                numStack.push(currentNum);
                strStack.push(currentStr);
                currentStr = new StringBuilder();
                currentNum = 0;
            } else if (c == ']') {
                // Pop and repeat
                int num = numStack.pop();
                StringBuilder prevStr = strStack.pop();
                
                // Repeat current string num times
                StringBuilder temp = new StringBuilder();
                for (int i = 0; i < num; i++) {
                    temp.append(currentStr);
                }
                
                // Append to previous string
                currentStr = prevStr.append(temp);
            } else {
                // Regular character
                currentStr.append(c);
            }
        }
        
        return currentStr.toString();
    }
    
    /**
     * Alternative recursive implementation.
     */
    public static String decodeStringRecursive(String s) {
        return decode(s, 0)[0];
    }
    
    /**
     * Helper method for recursive decoding.
     * Returns [decoded_string, next_index]
     */
    private static String[] decode(String s, int index) {
        StringBuilder sb = new StringBuilder();
        int num = 0;
        
        while (index < s.length()) {
            char c = s.charAt(index);
            
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
                index++;
            } else if (c == '[') {
                // Recursively decode the substring
                String[] result = decode(s, index + 1);
                String decodedStr = result[0];
                index = Integer.parseInt(result[1]);
                
                // Repeat the decoded string
                for (int i = 0; i < num; i++) {
                    sb.append(decodedStr);
                }
                num = 0;
            } else if (c == ']') {
                // Return current string and next index
                return new String[]{sb.toString(), String.valueOf(index + 1)};
            } else {
                // Regular character
                sb.append(c);
                index++;
            }
        }
        
        return new String[]{sb.toString(), String.valueOf(index)};
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Simple encoding
        assert decodeString("3[a]").equals("aaa") : "Test 1 failed";
        System.out.println("✓ Test 1 passed: \"3[a]\" = \"aaa\"");
        
        // Test case 2: Nested encoding
        assert decodeString("2[abc]3[cd]ef").equals("abcabccdcdcdef") : "Test 2 failed";
        System.out.println("✓ Test 2 passed: \"2[abc]3[cd]ef\" = \"abcabccdcdcdef\"");
        
        // Test case 3: Deeply nested
        assert decodeString("abc3[cd]xyz").equals("abccdcdcdxyz") : "Test 3 failed";
        System.out.println("✓ Test 3 passed: \"abc3[cd]xyz\" = \"abccdcdcdxyz\"");
        
        // Test case 4: Multiple levels of nesting
        assert decodeString("2[2[y]pq4[2[jk]e1[z]]]").equals("ypypqjkjkezjkjkezypy pqjkjkezjkjkez") : "Test 4 failed";
        System.out.println("✓ Test 4 passed: Complex nested encoding");
        
        // Test case 5: Single character
        assert decodeString("a").equals("a") : "Test 5 failed";
        System.out.println("✓ Test 5 passed: \"a\" = \"a\"");
        
        // Test case 6: Large number
        assert decodeString("10[a]").equals("aaaaaaaaaa") : "Test 6 failed";
        System.out.println("✓ Test 6 passed: \"10[a]\" = \"aaaaaaaaaa\"");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
