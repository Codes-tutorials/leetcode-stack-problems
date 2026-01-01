/**
 * Problem 20: Maximal Rectangle
 * 
 * Given a rows x cols binary matrix filled with 0's and 1's, find the largest rectangle containing only 1's and return its area.
 * 
 * Time Complexity: O(rows * cols)
 * Space Complexity: O(cols)
 */

import java.util.Stack;

public class MaximalRectangle {
    
    /**
     * Find the largest rectangle containing only 1's.
     * 
     * @param matrix the binary matrix
     * @return the area of the largest rectangle
     * 
     * Approach:
     * 1. Treat each row as the base of a histogram
     * 2. For each row, calculate heights (cumulative 1's)
     * 3. Use largest rectangle in histogram algorithm for each row
     * 4. Return maximum area found
     */
    public static int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0) {
            return 0;
        }
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int maxArea = 0;
        
        for (int i = 0; i < rows; i++) {
            // Update heights
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }
            
            // Find largest rectangle in histogram
            maxArea = Math.max(maxArea, largestRectangleArea(heights));
        }
        
        return maxArea;
    }
    
    /**
     * Find the largest rectangle in a histogram.
     */
    private static int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        
        for (int i = 0; i < heights.length; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] > heights[i]) {
                int h = heights[stack.pop()];
                int w = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, h * w);
            }
            stack.push(i);
        }
        
        while (!stack.isEmpty()) {
            int h = heights[stack.pop()];
            int w = stack.isEmpty() ? heights.length : heights.length - stack.peek() - 1;
            maxArea = Math.max(maxArea, h * w);
        }
        
        return maxArea;
    }
    
    /**
     * Dynamic programming approach.
     */
    public static int maximalRectangleDP(char[][] matrix) {
        if (matrix.length == 0) {
            return 0;
        }
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] left = new int[cols];
        int[] right = new int[cols];
        int[] height = new int[cols];
        int maxArea = 0;
        
        for (int i = 0; i < cols; i++) {
            right[i] = cols;
        }
        
        for (int i = 0; i < rows; i++) {
            int leftBound = 0, rightBound = cols;
            
            // Update height
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == '1') {
                    height[j]++;
                } else {
                    height[j] = 0;
                }
            }
            
            // Update left
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == '1') {
                    left[j] = Math.max(left[j], leftBound);
                } else {
                    left[j] = 0;
                    leftBound = j + 1;
                }
            }
            
            // Update right
            for (int j = cols - 1; j >= 0; j--) {
                if (matrix[i][j] == '1') {
                    right[j] = Math.min(right[j], rightBound);
                } else {
                    right[j] = cols;
                    rightBound = j;
                }
            }
            
            // Calculate area
            for (int j = 0; j < cols; j++) {
                maxArea = Math.max(maxArea, height[j] * (right[j] - left[j]));
            }
        }
        
        return maxArea;
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Basic example
        char[][] matrix1 = {
            {'1', '0', '1', '0', '0'},
            {'1', '0', '1', '1', '1'},
            {'1', '1', '1', '1', '1'},
            {'1', '0', '0', '1', '0'}
        };
        assert maximalRectangle(matrix1) == 6 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: Basic matrix = 6");
        
        // Test case 2: All zeros
        char[][] matrix2 = {
            {'0', '0'},
            {'0', '0'}
        };
        assert maximalRectangle(matrix2) == 0 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: All zeros = 0");
        
        // Test case 3: All ones
        char[][] matrix3 = {
            {'1', '1'},
            {'1', '1'}
        };
        assert maximalRectangle(matrix3) == 4 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: All ones = 4");
        
        // Test case 4: Single row
        char[][] matrix4 = {{'1', '1', '1', '1'}};
        assert maximalRectangle(matrix4) == 4 : "Test 4 failed";
        System.out.println("✓ Test 4 passed: Single row = 4");
        
        // Test case 5: Single column
        char[][] matrix5 = {{'1'}, {'1'}, {'1'}};
        assert maximalRectangle(matrix5) == 3 : "Test 5 failed";
        System.out.println("✓ Test 5 passed: Single column = 3");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
