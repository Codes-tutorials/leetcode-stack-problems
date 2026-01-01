/**
 * Problem 13: Largest Rectangle in Histogram
 * 
 * Given an array of integers heights representing the histogram's bar height where the width of each bar is 1,
 * return the area of the largest rectangle in the histogram.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;

public class LargestRectangleInHistogram {
    
    /**
     * Find the largest rectangle area in a histogram.
     * 
     * @param heights array of bar heights
     * @return the area of the largest rectangle
     * 
     * Approach:
     * 1. Use a monotonic increasing stack storing indices
     * 2. For each bar:
     *    - While stack is not empty and current height < height at stack top:
     *      - Pop index and calculate area with that height
     *      - Width extends from next index in stack to current index
     *    - Push current index
     * 3. Process remaining bars in stack
     */
    public static int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int n = heights.length;
        
        for (int i = 0; i < n; i++) {
            // Pop bars taller than current
            while (!stack.isEmpty() && heights[stack.peek()] > heights[i]) {
                int h = heights[stack.pop()];
                int w = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, h * w);
            }
            
            stack.push(i);
        }
        
        // Process remaining bars
        while (!stack.isEmpty()) {
            int h = heights[stack.pop()];
            int w = stack.isEmpty() ? n : n - stack.peek() - 1;
            maxArea = Math.max(maxArea, h * w);
        }
        
        return maxArea;
    }
    
    /**
     * Brute force approach for comparison (O(n^2)).
     */
    public static int largestRectangleAreaBruteForce(int[] heights) {
        int maxArea = 0;
        
        for (int i = 0; i < heights.length; i++) {
            int minHeight = heights[i];
            
            for (int j = i; j < heights.length; j++) {
                minHeight = Math.min(minHeight, heights[j]);
                int area = minHeight * (j - i + 1);
                maxArea = Math.max(maxArea, area);
            }
        }
        
        return maxArea;
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Basic example
        int[] heights1 = {2, 1, 5, 6, 2, 3};
        assert largestRectangleArea(heights1) == 10 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: [2,1,5,6,2,3] = 10");
        
        // Test case 2: Single bar
        int[] heights2 = {2};
        assert largestRectangleArea(heights2) == 2 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: [2] = 2");
        
        // Test case 3: Increasing heights
        int[] heights3 = {1, 2, 3, 4, 5};
        assert largestRectangleArea(heights3) == 9 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: [1,2,3,4,5] = 9");
        
        // Test case 4: Decreasing heights
        int[] heights4 = {5, 4, 3, 2, 1};
        assert largestRectangleArea(heights4) == 8 : "Test 4 failed";
        System.out.println("✓ Test 4 passed: [5,4,3,2,1] = 8");
        
        // Test case 5: All same height
        int[] heights5 = {3, 3, 3, 3};
        assert largestRectangleArea(heights5) == 12 : "Test 5 failed";
        System.out.println("✓ Test 5 passed: [3,3,3,3] = 12");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
