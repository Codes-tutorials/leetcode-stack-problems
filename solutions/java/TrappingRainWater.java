/**
 * Problem 14: Trapping Rain Water
 * 
 * Given n non-negative integers representing an elevation map where the width of each bar is 1,
 * compute how much water it can trap after raining.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;

public class TrappingRainWater {
    
    /**
     * Calculate the amount of trapped rainwater.
     * 
     * @param height array of elevation heights
     * @return the amount of water trapped
     * 
     * Approach:
     * 1. Use a monotonic decreasing stack storing indices
     * 2. For each bar:
     *    - While stack is not empty and current height > height at stack top:
     *      - Pop index (bottom of trapped water)
     *      - Calculate water trapped between current and previous bar
     *      - Width = current index - previous index - 1
     *      - Height = min(current height, previous height) - bottom height
     *    - Push current index
     */
    public static int trap(int[] height) {
        Stack<Integer> stack = new Stack<>();
        int water = 0;
        
        for (int i = 0; i < height.length; i++) {
            // Pop bars shorter than current
            while (!stack.isEmpty() && height[stack.peek()] < height[i]) {
                int bottom = stack.pop();
                
                if (stack.isEmpty()) {
                    break;
                }
                
                int left = stack.peek();
                int w = i - left - 1;
                int h = Math.min(height[i], height[left]) - height[bottom];
                water += w * h;
            }
            
            stack.push(i);
        }
        
        return water;
    }
    
    /**
     * Two-pointer approach (O(1) space).
     */
    public static int trapTwoPointer(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;
        
        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }
        
        return water;
    }
    
    /**
     * Dynamic programming approach.
     */
    public static int trapDP(int[] height) {
        if (height.length == 0) {
            return 0;
        }
        
        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }
        
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }
        
        int water = 0;
        for (int i = 0; i < n; i++) {
            water += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        
        return water;
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Basic example
        int[] height1 = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        assert trap(height1) == 6 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: [0,1,0,2,1,0,1,3,2,1,2,1] = 6");
        
        // Test case 2: Simple case
        int[] height2 = {4, 2, 0, 3, 2, 5};
        assert trap(height2) == 9 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: [4,2,0,3,2,5] = 9");
        
        // Test case 3: No water trapped
        int[] height3 = {1, 2, 3, 4, 5};
        assert trap(height3) == 0 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: [1,2,3,4,5] = 0");
        
        // Test case 4: Single bar
        int[] height4 = {5};
        assert trap(height4) == 0 : "Test 4 failed";
        System.out.println("✓ Test 4 passed: [5] = 0");
        
        // Test case 5: Two bars
        int[] height5 = {3, 0, 2};
        assert trap(height5) == 2 : "Test 5 failed";
        System.out.println("✓ Test 5 passed: [3,0,2] = 2");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
