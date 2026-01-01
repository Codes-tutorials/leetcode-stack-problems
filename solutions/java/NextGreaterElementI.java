/**
 * Problem 11: Next Greater Element I
 * 
 * The next greater element of some element x in an array is the first greater element to its right.
 * Given two distinct 0-indexed integer arrays nums1 and nums2, where nums1 is a subset of nums2.
 * For each element in nums1, find the next greater element in nums2.
 * 
 * Time Complexity: O(n + m)\n * Space Complexity: O(m)
 */

import java.util.Stack;
import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class NextGreaterElementI {
    
    /**
     * Find the next greater element for each element in nums1.
     * 
     * @param nums1 the query array\n     * @param nums2 the source array
     * @return array of next greater elements (-1 if not found)
     * 
     * Approach:
     * 1. Use a monotonic decreasing stack
     * 2. Iterate through nums2 from right to left
     * 3. For each element:
     *    - Pop elements smaller than current from stack
     *    - Top of stack is the next greater element
     *    - Push current element to stack
     * 4. Store results in a map for quick lookup
     */
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        
        // Process nums2 from right to left
        for (int num : nums2) {
            // Pop all elements smaller than current
            while (!stack.isEmpty() && stack.peek() < num) {
                stack.pop();
            }
            
            // If stack is not empty, top is the next greater element
            if (!stack.isEmpty()) {
                map.put(num, stack.peek());
            } else {
                map.put(num, -1);
            }
            
            // Push current element
            stack.push(num);
        }
        
        // Build result for nums1
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = map.get(nums1[i]);
        }
        
        return result;
    }
    
    /**
     * Alternative implementation processing from left to right.
     */
    public static int[] nextGreaterElementAlternative(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        
        // Process nums2 from left to right
        for (int num : nums2) {
            // Pop all elements smaller than current
            while (!stack.isEmpty() && stack.peek() < num) {
                map.put(stack.pop(), num);
            }
            stack.push(num);
        }
        
        // Remaining elements have no next greater element
        while (!stack.isEmpty()) {
            map.put(stack.pop(), -1);
        }
        
        // Build result for nums1
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = map.get(nums1[i]);
        }
        
        return result;
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Basic example
        int[] nums1_1 = {4, 1, 2};
        int[] nums2_1 = {1, 3, 4, 2};
        int[] expected1 = {-1, 3, -1};
        assert Arrays.equals(nextGreaterElement(nums1_1, nums2_1), expected1) : "Test 1 failed";
        System.out.println("✓ Test 1 passed: [4,1,2] in [1,3,4,2] = [-1,3,-1]");
        
        // Test case 2: All elements have next greater
        int[] nums1_2 = {2, 4};
        int[] nums2_2 = {1, 2, 3, 4};
        int[] expected2 = {3, -1};
        assert Arrays.equals(nextGreaterElement(nums1_2, nums2_2), expected2) : "Test 2 failed";
        System.out.println("✓ Test 2 passed: [2,4] in [1,2,3,4] = [3,-1]");
        
        // Test case 3: Single element
        int[] nums1_3 = {1};
        int[] nums2_3 = {1, 2};
        int[] expected3 = {2};
        assert Arrays.equals(nextGreaterElement(nums1_3, nums2_3), expected3) : "Test 3 failed";
        System.out.println("✓ Test 3 passed: [1] in [1,2] = [2]");
        
        // Test case 4: Descending order
        int[] nums1_4 = {3, 2, 1};
        int[] nums2_4 = {3, 2, 1};
        int[] expected4 = {-1, -1, -1};
        assert Arrays.equals(nextGreaterElement(nums1_4, nums2_4), expected4) : "Test 4 failed";
        System.out.println("✓ Test 4 passed: [3,2,1] in [3,2,1] = [-1,-1,-1]");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
