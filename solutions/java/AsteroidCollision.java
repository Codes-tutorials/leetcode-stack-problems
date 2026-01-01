/**
 * Problem 17: Asteroid Collision
 * 
 * We are given an array asteroids of integers representing asteroids in a row.
 * For each asteroid, the absolute value represents its size, and the sign represents its direction
 * (positive meaning right, negative meaning left).
 * Each asteroid moves at the same speed. Find out the state of the asteroids after all collisions.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Stack;
import java.util.Arrays;

public class AsteroidCollision {
    
    /**
     * Simulate asteroid collisions.
     * 
     * @param asteroids array of asteroids with direction and size
     * @return the state after all collisions
     * 
     * Approach:
     * 1. Use a stack to track surviving asteroids
     * 2. For each asteroid:
     *    - If moving right: push to stack
     *    - If moving left: check collisions with right-moving asteroids
     *      - If no collision: push to stack
     *      - If collision: determine survivor
     * 3. Return remaining asteroids
     */
    public static int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        
        for (int asteroid : asteroids) {
            boolean alive = true;
            
            while (alive && asteroid < 0 && !stack.isEmpty() && stack.peek() > 0) {
                int top = stack.pop();
                
                if (top < -asteroid) {
                    // Left-moving asteroid survives
                    continue;
                } else if (top == -asteroid) {
                    // Both explode
                    alive = false;
                } else {
                    // Right-moving asteroid survives
                    stack.push(top);
                    alive = false;
                }
            }
            
            if (alive) {
                stack.push(asteroid);
            }
        }
        
        // Convert stack to array
        int[] result = new int[stack.size()];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = stack.pop();
        }
        
        return result;
    }
    
    /**
     * Alternative implementation using ArrayList.
     */
    public static int[] asteroidCollisionList(int[] asteroids) {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        
        for (int asteroid : asteroids) {
            boolean alive = true;
            
            for (int i = list.size() - 1; i >= 0 && alive; i--) {
                int prev = list.get(i);
                
                if (prev > 0 && asteroid < 0) {
                    if (prev < -asteroid) {
                        list.remove(i);
                    } else if (prev == -asteroid) {
                        list.remove(i);
                        alive = false;
                    } else {
                        alive = false;
                    }
                }
            }
            
            if (alive) {
                list.add(asteroid);
            }
        }
        
        int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }
        return result;
    }
    
    // Test cases
    public static void main(String[] args) {
        // Test case 1: Basic collision
        int[] asteroids1 = {5, 10, -5};
        int[] expected1 = {5, 10};
        assert Arrays.equals(asteroidCollision(asteroids1), expected1) : "Test 1 failed";
        System.out.println("✓ Test 1 passed: [5,10,-5] = [5,10]");
        
        // Test case 2: All explode
        int[] asteroids2 = {8, -8};
        int[] expected2 = {};
        assert Arrays.equals(asteroidCollision(asteroids2), expected2) : "Test 2 failed";
        System.out.println("✓ Test 2 passed: [8,-8] = []");
        
        // Test case 3: No collision
        int[] asteroids3 = {10, 2, -5};
        int[] expected3 = {10};
        assert Arrays.equals(asteroidCollision(asteroids3), expected3) : "Test 3 failed";
        System.out.println("✓ Test 3 passed: [10,2,-5] = [10]");
        
        // Test case 4: Multiple collisions
        int[] asteroids4 = {-2, -1, 1, 2};
        int[] expected4 = {-2, -1, 1, 2};
        assert Arrays.equals(asteroidCollision(asteroids4), expected4) : "Test 4 failed";
        System.out.println("✓ Test 4 passed: [-2,-1,1,2] = [-2,-1,1,2]");
        
        // Test case 5: Complex case
        int[] asteroids5 = {1, -2, -2, -2};
        int[] expected5 = {-2, -2, -2};
        assert Arrays.equals(asteroidCollision(asteroids5), expected5) : "Test 5 failed";
        System.out.println("✓ Test 5 passed: [1,-2,-2,-2] = [-2,-2,-2]");
        
        System.out.println("\nAll tests passed! ✓");
    }
}
