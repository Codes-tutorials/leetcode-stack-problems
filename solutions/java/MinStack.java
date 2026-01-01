/**
 * Problem 2: Min Stack
 * 
 * Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.
 * 
 * Time Complexity: O(1) for all operations
 * Space Complexity: O(n) - two stacks
 */

import java.util.Stack;

public class MinStack {
    private Stack<Integer> stack;
    private Stack<Integer> minStack;
    
    /**
     * Initialize the stack.
     * 
     * Approach:
     * 1. Maintain two stacks: one for values, one for minimums
     * 2. When pushing: always push to main stack, push to min stack if it's the new minimum
     * 3. When popping: pop from both stacks if the popped value is the current minimum
     * 4. getMin() returns top of min stack in O(1)
     */
    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }
    
    /**
     * Push value onto the stack.
     * 
     * @param val the value to push
     */
    public void push(int val) {
        stack.push(val);
        
        // Push to minStack if it's empty or val is <= current minimum
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }
    
    /**
     * Remove the element on top of the stack.
     */
    public void pop() {
        if (stack.isEmpty()) {
            return;
        }
        
        int val = stack.pop();
        
        // If popped value is the current minimum, pop from minStack too
        if (val == minStack.peek()) {
            minStack.pop();
        }
    }
    
    /**
     * Get the top element of the stack.
     * 
     * @return the top element
     */
    public int top() {
        return stack.peek();
    }
    
    /**
     * Retrieve the minimum element in the stack.
     * 
     * @return the minimum element
     */
    public int getMin() {
        return minStack.peek();
    }
    
    // Test cases
    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        
        // Test case 1: Basic operations
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        assert minStack.getMin() == -3 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: getMin() returns -3");
        
        minStack.pop();
        assert minStack.top() == 0 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: top() returns 0");
        
        assert minStack.getMin() == -2 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: getMin() returns -2");
        
        // Test case 2: Duplicate minimums
        MinStack minStack2 = new MinStack();
        minStack2.push(1);
        minStack2.push(1);
        minStack2.push(1);
        assert minStack2.getMin() == 1 : "Test 4 failed";
        System.out.println("✓ Test 4 passed: handles duplicate minimums");
        
        minStack2.pop();
        assert minStack2.getMin() == 1 : "Test 5 failed";
        System.out.println("✓ Test 5 passed: minimum still 1 after pop");
        
        // Test case 3: Increasing values
        MinStack minStack3 = new MinStack();
        minStack3.push(1);
        minStack3.push(2);
        minStack3.push(3);
        assert minStack3.getMin() == 1 : "Test 6 failed";
        System.out.println("✓ Test 6 passed: minimum is 1 for increasing sequence");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
