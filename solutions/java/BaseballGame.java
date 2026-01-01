/**
 * Problem 4: Baseball Game
 * 
 * You are keeping score for a baseball game with strange rules.
 * - An integer: record that many points
 * - "C": invalidate the previous score
 * - "D": double the previous score
 * - "*": double the previous two scores
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;

public class BaseballGame {
    
    /**
     * Calculate the total score after processing all operations.
     * 
     * @param operations array of operations
     * @return the total score
     * 
     * Approach:
     * 1. Use a stack to store valid scores
     * 2. For each operation:
     *    - If integer: push to stack
     *    - If "C": pop the last score
     *    - If "D": push double of last score
     *    - If "*": double last two scores
     * 3. Sum all scores in stack
     */
    public static int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        
        for (String op : operations) {
            if (op.equals("C")) {
                // Invalidate previous score
                stack.pop();
            } else if (op.equals("D")) {
                // Double the previous score
                stack.push(2 * stack.peek());
            } else if (op.equals("*")) {
                // Double the previous two scores
                int last = stack.pop();
                int secondLast = stack.peek();
                stack.push(last);
                stack.push(2 * last);
                stack.push(2 * secondLast);
            } else {
                // It's a number
                stack.push(Integer.parseInt(op));
            }
        }
        
        // Calculate total score
        int total = 0;
        for (int score : stack) {
            total += score;
        }
        return total;
    }
    
    /**
     * Alternative implementation using array instead of stack.
     */
    public static int calPointsArray(String[] operations) {
        int[] scores = new int[operations.length];
        int index = 0;
        
        for (String op : operations) {
            if (op.equals("C")) {
                index--;
            } else if (op.equals("D")) {
                scores[index] = 2 * scores[index - 1];
                index++;
            } else if (op.equals("*")) {
                scores[index] = 2 * scores[index - 1];
                if (index > 0) {
                    scores[index - 1] *= 2;
                }
                index++;
            } else {
                scores[index] = Integer.parseInt(op);
                index++;
            }
        }
        
        int total = 0;
        for (int i = 0; i < index; i++) {
            total += scores[i];
        }
        return total;
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Basic operations
        String[] ops1 = {"5", "2", "C", "D", "+"};
        assert calPoints(ops1) == 30 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: [5,2,C,D,+] = 30");
        
        // Test case 2: With asterisk
        String[] ops2 = {"5", "-2", "4", "C", "D", "9", "+", "+"};
        assert calPoints(ops2) == 27 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: [5,-2,4,C,D,9,+,+] = 27");
        
        // Test case 3: Single operation
        String[] ops3 = {"1"};
        assert calPoints(ops3) == 1 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: [1] = 1");
        
        // Test case 4: Multiple C operations
        String[] ops4 = {"1", "C", "2", "C", "3"};
        assert calPoints(ops4) == 3 : "Test 4 failed";
        System.out.println("✓ Test 4 passed: [1,C,2,C,3] = 3");
        
        // Test case 5: Negative numbers
        String[] ops5 = {"-1", "C", "2", "D", "+"};
        assert calPoints(ops5) == 6 : "Test 5 failed";
        System.out.println("✓ Test 5 passed: [-1,C,2,D,+] = 6");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
