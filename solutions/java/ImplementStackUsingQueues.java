/**
 * Problem 3: Implement Stack using Queues
 * 
 * Implement a last-in-first-out (LIFO) stack using only two queues.
 * 
 * Time Complexity: O(n) for push, O(1) for pop/top/empty
 * Space Complexity: O(n)
 */

import java.util.Queue;
import java.util.LinkedList;

public class ImplementStackUsingQueues {
    private Queue<Integer> q1;
    private Queue<Integer> q2;
    
    /**
     * Initialize the stack.
     * 
     * Approach:
     * 1. Use two queues: q1 (main) and q2 (helper)
     * 2. For push: move all elements from q1 to q2, add new element to q1, move back from q2
     * 3. For pop/top: simply remove/peek from q1
     * 4. This maintains LIFO order in q1
     */
    public ImplementStackUsingQueues() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }
    
    /**
     * Push element x onto stack.
     * 
     * @param x the element to push
     */
    public void push(int x) {
        // Move all elements from q1 to q2
        while (!q1.isEmpty()) {
            q2.offer(q1.poll());
        }
        
        // Add new element to q1
        q1.offer(x);
        
        // Move all elements back from q2 to q1
        while (!q2.isEmpty()) {
            q1.offer(q2.poll());
        }
    }
    
    /**
     * Remove the element on top of the stack.
     * 
     * @return the element that was removed
     */
    public int pop() {
        return q1.poll();
    }
    
    /**
     * Get the top element.
     * 
     * @return the top element
     */
    public int top() {
        return q1.peek();
    }
    
    /**
     * Check if the stack is empty.
     * 
     * @return true if empty, false otherwise
     */
    public boolean empty() {
        return q1.isEmpty();
    }
    
    // Test cases
    public static void main(String[] args) {
        ImplementStackUsingQueues stack = new ImplementStackUsingQueues();
        
        // Test case 1: Basic push and pop
        stack.push(1);
        stack.push(2);
        assert stack.top() == 2 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: top() returns 2");
        
        assert stack.pop() == 2 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: pop() returns 2");
        
        assert stack.top() == 1 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: top() returns 1");
        
        // Test case 2: Multiple operations
        ImplementStackUsingQueues stack2 = new ImplementStackUsingQueues();
        stack2.push(1);
        stack2.push(2);
        stack2.push(3);
        assert stack2.pop() == 3 : "Test 4 failed";
        assert stack2.pop() == 2 : "Test 5 failed";
        assert stack2.pop() == 1 : "Test 6 failed";
        System.out.println("✓ Test 4-6 passed: LIFO order maintained");
        
        // Test case 3: Empty check
        ImplementStackUsingQueues stack3 = new ImplementStackUsingQueues();
        assert stack3.empty() == true : "Test 7 failed";
        System.out.println("✓ Test 7 passed: empty() returns true for new stack");
        
        stack3.push(1);
        assert stack3.empty() == false : "Test 8 failed";
        System.out.println("✓ Test 8 passed: empty() returns false after push");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
