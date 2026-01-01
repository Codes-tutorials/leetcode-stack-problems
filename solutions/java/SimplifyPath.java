/**
 * Problem 16: Simplify Path
 * 
 * Given a string path, which is an absolute path (starting with a slash '/') to a file or directory in a Unix-style file system,
 * convert it to the simplified canonical path.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;

public class SimplifyPath {
    
    /**
     * Simplify a Unix file path.
     * 
     * @param path the file path
     * @return the simplified canonical path
     * 
     * Approach:
     * 1. Use a stack to store directory names
     * 2. Split path by '/'
     * 3. For each part:
     *    - If empty or '.': skip
     *    - If '..': pop from stack if not empty
     *    - Otherwise: push to stack
     * 4. Build result from stack
     */
    public static String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        String[] parts = path.split("/");
        
        for (String part : parts) {
            if (part.isEmpty() || part.equals(".")) {
                // Skip empty and current directory
                continue;
            } else if (part.equals("..")) {
                // Go to parent directory
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                // Add directory to stack
                stack.push(part);
            }
        }
        
        // Build result
        StringBuilder sb = new StringBuilder();
        for (String dir : stack) {
            sb.append("/").append(dir);
        }
        
        return sb.length() == 0 ? "/" : sb.toString();
    }
    
    /**
     * Alternative implementation using Deque.
     */
    public static String simplifyPathDeque(String path) {
        java.util.Deque<String> deque = new java.util.LinkedList<>();
        String[] parts = path.split("/");
        
        for (String part : parts) {
            if (part.isEmpty() || part.equals(".")) {
                continue;
            } else if (part.equals("..")) {
                if (!deque.isEmpty()) {
                    deque.pollLast();
                }
            } else {
                deque.addLast(part);
            }
        }
        
        StringBuilder sb = new StringBuilder();
        while (!deque.isEmpty()) {
            sb.append("/").append(deque.pollFirst());
        }
        
        return sb.length() == 0 ? "/" : sb.toString();
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Simple path
        assert simplifyPath("/home/").equals("/home") : "Test 1 failed";
        System.out.println("✓ Test 1 passed: \"/home/\" = \"/home\"");
        
        // Test case 2: With dots
        assert simplifyPath("/../").equals("/") : "Test 2 failed";
        System.out.println("✓ Test 2 passed: \"/../\" = \"/\"");
        
        // Test case 3: Complex path
        assert simplifyPath("/home/user/Documents/..").equals("/home/user") : "Test 3 failed";
        System.out.println("✓ Test 3 passed: \"/home/user/Documents/..\" = \"/home/user\"");
        
        // Test case 4: Multiple slashes
        assert simplifyPath("/a/./b/../../c/").equals("/c") : "Test 4 failed";
        System.out.println("✓ Test 4 passed: \"/a/./b/../../c/\" = \"/c\"");
        
        // Test case 5: Root directory
        assert simplifyPath("/").equals("/") : "Test 5 failed";
        System.out.println("✓ Test 5 passed: \"/\" = \"/\"");
        
        // Test case 6: Current directory
        assert simplifyPath("/a/./b/./c/./d/").equals("/a/b/c/d") : "Test 6 failed";
        System.out.println("✓ Test 6 passed: \"/a/./b/./c/./d/\" = \"/a/b/c/d\"");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
