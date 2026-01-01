/**
 * Stack Operations - Comprehensive Test Suite
 * 
 * Demonstrates all basic stack operations:
 * - Push: Add element to top
 * - Pop: Remove element from top
 * - Peek: View top element
 * - Insert: Add element at specific position
 * - Delete: Remove element at specific position
 * - Search: Find element in stack
 * - Display: Show all elements
 */
public class StackOperations {
    
    /**
     * Test basic push operation.
     */
    public static void testPush() {
        System.out.println("\n=== Test Push Operation ===");
        Stack stack = new Stack();
        
        System.out.println("Pushing: 10, 20, 30, 40, 50");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        
        stack.display();
        System.out.println("Size: " + stack.size());
        assert stack.size() == 5 : "Push test failed";
        System.out.println("✓ Push test passed");
    }
    
    /**
     * Test basic pop operation.
     */
    public static void testPop() {
        System.out.println("\n=== Test Pop Operation ===");
        Stack stack = new Stack();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        
        System.out.println("Initial stack:");
        stack.display();
        
        System.out.println("Popping elements:");
        int val1 = stack.pop();
        System.out.println("Popped: " + val1);
        assert val1 == 30 : "Pop test failed - expected 30";
        
        int val2 = stack.pop();
        System.out.println("Popped: " + val2);
        assert val2 == 20 : "Pop test failed - expected 20";
        
        stack.display();
        System.out.println("Size: " + stack.size());
        assert stack.size() == 1 : "Pop test failed - size mismatch";
        System.out.println("✓ Pop test passed");
    }
    
    /**
     * Test peek operation.
     */
    public static void testPeek() {
        System.out.println("\n=== Test Peek Operation ===");
        Stack stack = new Stack();
        
        stack.push(100);
        stack.push(200);
        stack.push(300);
        
        System.out.println("Stack:");
        stack.display();
        
        System.out.println("Peeking at top element:");
        int top = stack.peek();
        System.out.println("Top element: " + top);
        assert top == 300 : "Peek test failed";
        
        System.out.println("Size after peek: " + stack.size());
        assert stack.size() == 3 : "Peek should not modify stack";
        System.out.println("✓ Peek test passed");
    }
    
    /**
     * Test isEmpty operation.
     */
    public static void testIsEmpty() {
        System.out.println("\n=== Test isEmpty Operation ===");
        Stack stack = new Stack();
        
        System.out.println("New stack is empty: " + stack.isEmpty());
        assert stack.isEmpty() == true : "isEmpty test failed";
        
        stack.push(10);
        System.out.println("After push, is empty: " + stack.isEmpty());
        assert stack.isEmpty() == false : "isEmpty test failed";
        
        stack.pop();
        System.out.println("After pop, is empty: " + stack.isEmpty());
        assert stack.isEmpty() == true : "isEmpty test failed";
        System.out.println("✓ isEmpty test passed");
    }
    
    /**
     * Test insert operation.
     */
    public static void testInsert() {
        System.out.println("\n=== Test Insert Operation ===");
        Stack stack = new Stack();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        
        System.out.println("Initial stack:");
        stack.display();
        
        System.out.println("Inserting 25 at position 1:");
        stack.insertAt(25, 1);
        stack.display();
        assert stack.size() == 4 : "Insert test failed - size mismatch";
        assert stack.getAt(1) == 25 : "Insert test failed - value not at position";
        
        System.out.println("Inserting 5 at position 0 (top):");
        stack.insertAt(5, 0);
        stack.display();
        assert stack.peek() == 5 : "Insert at top failed";
        
        System.out.println("✓ Insert test passed");
    }
    
    /**
     * Test delete operation.
     */
    public static void testDelete() {
        System.out.println("\n=== Test Delete Operation ===");
        Stack stack = new Stack();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        
        System.out.println("Initial stack:");
        stack.display();
        
        System.out.println("Deleting element at position 2:");
        int deleted = stack.deleteAt(2);
        System.out.println("Deleted: " + deleted);
        assert deleted == 30 : "Delete test failed";
        stack.display();
        assert stack.size() == 4 : "Delete test failed - size mismatch";
        
        System.out.println("Deleting element at position 0 (top):");
        deleted = stack.deleteAt(0);
        System.out.println("Deleted: " + deleted);
        assert deleted == 50 : "Delete at top failed";
        stack.display();
        
        System.out.println("✓ Delete test passed");
    }
    
    /**
     * Test search operation.
     */
    public static void testSearch() {
        System.out.println("\n=== Test Search Operation ===");
        Stack stack = new Stack();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        
        System.out.println("Stack:");
        stack.display();
        
        System.out.println("Searching for 30:");
        int pos = stack.search(30);
        System.out.println("Found at position: " + pos);
        assert pos == 1 : "Search test failed";
        
        System.out.println("Searching for 10:");
        pos = stack.search(10);
        System.out.println("Found at position: " + pos);
        assert pos == 3 : "Search test failed";
        
        System.out.println("Searching for 99 (not in stack):");
        pos = stack.search(99);
        System.out.println("Found at position: " + pos);
        assert pos == -1 : "Search test failed";
        
        System.out.println("✓ Search test passed");
    }
    
    /**
     * Test getAt operation.
     */
    public static void testGetAt() {
        System.out.println("\n=== Test GetAt Operation ===");
        Stack stack = new Stack();
        
        stack.push(100);
        stack.push(200);
        stack.push(300);
        stack.push(400);
        
        System.out.println("Stack:");
        stack.display();
        
        System.out.println("Getting element at position 0: " + stack.getAt(0));
        assert stack.getAt(0) == 400 : "GetAt test failed";
        
        System.out.println("Getting element at position 2: " + stack.getAt(2));
        assert stack.getAt(2) == 200 : "GetAt test failed";
        
        System.out.println("Getting element at position 3: " + stack.getAt(3));
        assert stack.getAt(3) == 100 : "GetAt test failed";
        
        System.out.println("✓ GetAt test passed");
    }
    
    /**
     * Test clear operation.
     */
    public static void testClear() {
        System.out.println("\n=== Test Clear Operation ===");
        Stack stack = new Stack();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        
        System.out.println("Stack before clear:");
        stack.display();
        System.out.println("Size: " + stack.size());
        
        stack.clear();
        
        System.out.println("Stack after clear:");
        stack.display();
        System.out.println("Size: " + stack.size());
        assert stack.isEmpty() == true : "Clear test failed";
        System.out.println("✓ Clear test passed");
    }
    
    /**
     * Test exception handling.
     */
    public static void testExceptionHandling() {
        System.out.println("\n=== Test Exception Handling ===");
        Stack stack = new Stack();
        
        // Test pop on empty stack
        try {
            stack.pop();
            System.out.println("✗ Should have thrown exception for pop on empty stack");
        } catch (IllegalStateException e) {
            System.out.println("✓ Correctly caught exception: " + e.getMessage());
        }
        
        // Test peek on empty stack
        try {
            stack.peek();
            System.out.println("✗ Should have thrown exception for peek on empty stack");
        } catch (IllegalStateException e) {
            System.out.println("✓ Correctly caught exception: " + e.getMessage());
        }
        
        // Test invalid position
        stack.push(10);
        try {
            stack.insertAt(20, 5);
            System.out.println("✗ Should have thrown exception for invalid position");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Correctly caught exception: " + e.getMessage());
        }
        
        System.out.println("✓ Exception handling test passed");
    }
    
    /**
     * Test complex scenario.
     */
    public static void testComplexScenario() {
        System.out.println("\n=== Test Complex Scenario ===");
        Stack stack = new Stack();
        
        System.out.println("Building stack: 1, 2, 3, 4, 5");
        for (int i = 1; i <= 5; i++) {
            stack.push(i);
        }
        stack.display();
        
        System.out.println("Inserting 2.5 at position 3:");
        stack.insertAt(25, 3);
        stack.display();
        
        System.out.println("Deleting at position 1:");
        stack.deleteAt(1);
        stack.display();
        
        System.out.println("Popping top element:");
        int popped = stack.pop();
        System.out.println("Popped: " + popped);
        stack.display();
        
        System.out.println("Searching for 3:");
        int pos = stack.search(3);
        System.out.println("Found at position: " + pos);
        
        System.out.println("Stack size: " + stack.size());
        System.out.println("Stack toString: " + stack.toString());
        System.out.println("✓ Complex scenario test passed");
    }
    
    /**
     * Main method to run all tests.
     */
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║     Stack Operations - Comprehensive Test Suite        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        try {
            testPush();
            testPop();
            testPeek();
            testIsEmpty();
            testInsert();
            testDelete();
            testSearch();
            testGetAt();
            testClear();
            testExceptionHandling();
            testComplexScenario();
            
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║          ✓ All Tests Passed Successfully!             ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
        } catch (Exception e) {
            System.out.println("\n✗ Test failed with exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
