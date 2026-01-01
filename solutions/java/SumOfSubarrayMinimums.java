/**
 * Problem 19: Sum of Subarray Minimums
 * 
 * Given an array of integers arr, find the sum of min(b), where b ranges over every (contiguous) subarray of arr.
 * Since the answer may be large, return the answer modulo 10^9 + 7.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;

public class SumOfSubarrayMinimums {
    
    private static final int MOD = 1_000_000_007;
    
    /**
     * Calculate the sum of minimum elements in all subarrays.
     * 
     * @param arr the input array
     * @return the sum modulo 10^9 + 7
     * 
     * Approach:
     * 1. For each element, find how many subarrays it is the minimum
     * 2. Use monotonic stacks to find:
     *    - Left: distance to previous smaller element
     *    - Right: distance to next smaller element
     * 3. Contribution = arr[i] * left * right
     * 4. Sum all contributions
     */
    public static int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int[] left = new int[n];   // Distance to previous smaller element
        int[] right = new int[n];  // Distance to next smaller element
        
        // Find left distances
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }
        
        // Clear stack for right distances
        stack.clear();
        
        // Find right distances
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }
        
        // Calculate sum
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) arr[i] * left[i] * right[i];
            sum %= MOD;
        }
        
        return (int) sum;
    }
    
    /**
     * Alternative implementation using single pass.
     */
    public static int sumSubarrayMinsOptimized(int[] arr) {
        int n = arr.length;
        long sum = 0;
        Stack<int[]> stack = new Stack<>();  // Store [value, count]
        
        for (int num : arr) {
            int count = 1;
            
            // Pop all elements >= current
            while (!stack.isEmpty() && stack.peek()[0] > num) {
                int[] top = stack.pop();
                sum += (long) top[0] * top[1];
                sum %= MOD;
                count += top[1];
            }
            
            sum += (long) num * count;
            sum %= MOD;
            
            stack.push(new int[]{num, count});
        }
        
        // Add remaining elements
        while (!stack.isEmpty()) {
            int[] top = stack.pop();
            sum += (long) top[0] * top[1];
            sum %= MOD;
        }
        
        return (int) sum;
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Basic example
        int[] arr1 = {3, 1, 2, 4};
        assert sumSubarrayMins(arr1) == 17 : "Test 1 failed";
        System.out.println("✓ Test 1 passed: [3,1,2,4] = 17");
        
        // Test case 2: Single element
        int[] arr2 = {11, 81, 94, 43, 3};
        assert sumSubarrayMins(arr2) == 444 : "Test 2 failed";
        System.out.println("✓ Test 2 passed: [11,81,94,43,3] = 444");
        
        // Test case 3: Increasing array
        int[] arr3 = {1, 2, 3, 4};
        assert sumSubarrayMins(arr3) == 20 : "Test 3 failed";
        System.out.println("✓ Test 3 passed: [1,2,3,4] = 20");
        
        // Test case 4: Decreasing array
        int[] arr4 = {4, 3, 2, 1};
        assert sumSubarrayMins(arr4) == 20 : "Test 4 failed";
        System.out.println("✓ Test 4 passed: [4,3,2,1] = 20");
        
        // Test case 5: All same elements
        int[] arr5 = {5, 5, 5, 5};
        assert sumSubarrayMins(arr5) == 50 : "Test 5 failed";
        System.out.println("✓ Test 5 passed: [5,5,5,5] = 50");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
