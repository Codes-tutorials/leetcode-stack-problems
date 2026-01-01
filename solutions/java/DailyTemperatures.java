/**
 * Problem 12: Daily Temperatures
 * 
 * Given an array of integers temperatures representing the daily temperatures,
 * return an array answer such that answer[i] is the number of days you have to wait after the ith day
 * to get a warmer temperature.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;
import java.util.Arrays;

public class DailyTemperatures {
    
    /**
     * Find the number of days until a warmer temperature.
     * 
     * @param temperatures array of daily temperatures
     * @return array of days to wait for warmer temperature
     * 
     * Approach:
     * 1. Use a monotonic decreasing stack storing indices
     * 2. For each day:
     *    - While stack is not empty and current temp > temp at stack top:
     *      - Pop index and calculate days difference
     *      - Store result
     *    - Push current index
     * 3. Remaining indices have no warmer day (result = 0)
     */
    public static int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>();
        
        for (int i = 0; i < n; i++) {
            // Pop all temperatures smaller than current
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                int prevIndex = stack.pop();
                result[prevIndex] = i - prevIndex;
            }
            
            // Push current index
            stack.push(i);
        }
        
        // Remaining indices have result = 0 (already initialized)
        return result;
    }
    
    /**
     * Alternative implementation using backward iteration.
     */
    public static int[] dailyTemperaturesBackward(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        
        for (int i = n - 2; i >= 0; i--) {
            int j = i + 1;
            
            while (j < n) {
                if (temperatures[j] > temperatures[i]) {
                    result[i] = j - i;
                    break;
                }
                
                // Skip to next potential warmer day
                if (result[j] == 0) {
                    break;
                }
                j += result[j];
            }
        }
        
        return result;
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Basic example
        int[] temps1 = {73, 74, 75, 71, 69, 72, 76, 73};
        int[] expected1 = {1, 1, 4, 2, 1, 1, 0, 0};
        assert Arrays.equals(dailyTemperatures(temps1), expected1) : "Test 1 failed";
        System.out.println("✓ Test 1 passed: [73,74,75,71,69,72,76,73] = [1,1,4,2,1,1,0,0]");
        
        // Test case 2: Increasing temperatures
        int[] temps2 = {30, 40, 50, 60};
        int[] expected2 = {1, 1, 1, 0};
        assert Arrays.equals(dailyTemperatures(temps2), expected2) : "Test 2 failed";
        System.out.println("✓ Test 2 passed: [30,40,50,60] = [1,1,1,0]");
        
        // Test case 3: Decreasing temperatures
        int[] temps3 = {30, 25, 20, 15};
        int[] expected3 = {0, 0, 0, 0};
        assert Arrays.equals(dailyTemperatures(temps3), expected3) : "Test 3 failed";
        System.out.println("✓ Test 3 passed: [30,25,20,15] = [0,0,0,0]");
        
        // Test case 4: Single element
        int[] temps4 = {100};
        int[] expected4 = {0};
        assert Arrays.equals(dailyTemperatures(temps4), expected4) : "Test 4 failed";
        System.out.println("✓ Test 4 passed: [100] = [0]");
        
        // Test case 5: Duplicate temperatures
        int[] temps5 = {30, 30, 40};
        int[] expected5 = {2, 1, 0};
        assert Arrays.equals(dailyTemperatures(temps5), expected5) : "Test 5 failed";
        System.out.println("✓ Test 5 passed: [30,30,40] = [2,1,0]");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
