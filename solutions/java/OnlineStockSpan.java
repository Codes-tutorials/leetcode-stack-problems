/**
 * Problem 18: Online Stock Span
 * 
 * Design an algorithm that collects daily price quotes for some stock and returns the span of that stock's price for the current day.
 * The span S of the stock's price on a given day is defined as the maximum number of consecutive days just before the given day,
 * for which the price of the stock on the current day is less than or equal to its price on the given day.
 * 
 * Time Complexity: O(n) amortized
 * Space Complexity: O(n)
 */

import java.util.Stack;

public class OnlineStockSpan {
    
    private Stack<int[]> stack;  // Store [price, span]
    
    /**
     * Initialize the stock span calculator.
     */
    public OnlineStockSpan() {
        stack = new Stack<>();
    }
    
    /**
     * Return the span of the stock's price for the current day.
     * 
     * @param price the price of the stock on the current day
     * @return the span
     * 
     * Approach:
     * 1. Use a monotonic decreasing stack storing [price, span]
     * 2. For each price:
     *    - Initialize span = 1
     *    - While stack is not empty and top price <= current price:
     *      - Pop and add its span to current span
     *    - Push [price, span] to stack
     * 3. Return the span
     */
    public int next(int price) {
        int span = 1;
        
        // Pop all prices <= current price and accumulate their spans
        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            span += stack.pop()[1];
        }
        
        // Push current price and span
        stack.push(new int[]{price, span});
        
        return span;
    }
    
    /**
     * Alternative implementation storing indices.
     */
    public static class OnlineStockSpanAlt {
        private Stack<int[]> stack;  // Store [price, index]
        private int index;
        
        public OnlineStockSpanAlt() {
            stack = new Stack<>();
            index = -1;
        }
        
        public int next(int price) {
            index++;
            
            while (!stack.isEmpty() && stack.peek()[0] <= price) {
                stack.pop();
            }
            
            int span = stack.isEmpty() ? index + 1 : index - stack.peek()[1];
            stack.push(new int[]{price, index});
            
            return span;
        }
    }
    
    // Test cases
    public static void main(String[] args) {
        OnlineStockSpan stockSpan = new OnlineStockSpan();
        
        // Test case 1: Basic sequence
        assert stockSpan.next(100) == 1 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: next(100) = 1");
        
        assert stockSpan.next(80) == 1 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: next(80) = 1");
        
        assert stockSpan.next(60) == 1 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: next(60) = 1");
        
        assert stockSpan.next(70) == 2 : "Test 4 failed";
        System.out.println("✓ Test 4 passed: next(70) = 2");
        
        assert stockSpan.next(60) == 1 : "Test 5 failed";
        System.out.println("✓ Test 5 passed: next(60) = 1");
        
        assert stockSpan.next(75) == 4 : "Test 6 failed";
        System.out.println("✓ Test 6 passed: next(75) = 4");
        
        assert stockSpan.next(85) == 6 : "Test 7 failed";
        System.out.println("✓ Test 7 passed: next(85) = 6");
        
        // Test case 2: Increasing prices
        OnlineStockSpan stockSpan2 = new OnlineStockSpan();
        assert stockSpan2.next(1) == 1 : "Test 8 failed";
        assert stockSpan2.next(2) == 2 : "Test 9 failed";
        assert stockSpan2.next(3) == 3 : "Test 10 failed";
        System.out.println("✓ Test 8-10 passed: Increasing prices");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
