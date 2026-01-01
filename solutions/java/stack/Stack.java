/**
 * Stack Implementation using Linked List (Node-based)
 * 
 * A Last-In-First-Out (LIFO) data structure where elements are added and removed
 * from the same end (top of the stack).
 * 
 * Time Complexity:
 *   - Push: O(1)
 *   - Pop: O(1)
 *   - Peek: O(1)
 *   - isEmpty: O(1)
 *   - Size: O(1)
 * 
 * Space Complexity: O(n) where n is the number of elements
 */
public class Stack {
    private Node top;
    private int size;
    
    /**
     * Constructor to create an empty stack.
     */
    public Stack() {
        this.top = null;
        this.size = 0;
    }
    
    /**
     * Push an element onto the stack.
     * 
     * Adds a new element at the top of the stack.
     * Time Complexity: O(1)
     * 
     * @param data the value to push
     */
    public void push(int data) {
        Node newNode = new Node(data);
        
        if (isEmpty()) {
            // Stack is empty, new node becomes the top
            this.top = newNode;
        } else {
            // Link new node to current top and update top
            newNode.setNext(this.top);
            this.top = newNode;
        }
        
        this.size++;
    }
    
    /**
     * Pop an element from the stack.
     * 
     * Removes and returns the top element from the stack.
     * Time Complexity: O(1)
     * 
     * @return the value at the top of the stack
     * @throws IllegalStateException if stack is empty
     */
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty. Cannot pop.");
        }
        
        int data = this.top.getData();
        this.top = this.top.getNext();
        this.size--;
        
        return data;
    }
    
    /**
     * Peek at the top element without removing it.
     * 
     * Returns the value at the top of the stack without modifying the stack.
     * Time Complexity: O(1)
     * 
     * @return the value at the top of the stack
     * @throws IllegalStateException if stack is empty
     */
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty. Cannot peek.");
        }
        
        return this.top.getData();
    }
    
    /**
     * Check if the stack is empty.
     * 
     * Time Complexity: O(1)
     * 
     * @return true if stack is empty, false otherwise
     */
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    /**
     * Get the number of elements in the stack.
     * 
     * Time Complexity: O(1)
     * 
     * @return the number of elements
     */
    public int size() {
        return this.size;
    }
    
    /**
     * Insert an element at a specific position in the stack.
     * 
     * Position 0 is the top of the stack.
     * Time Complexity: O(n) in worst case
     * 
     * @param data the value to insert
     * @param position the position to insert at (0 = top)
     * @throws IllegalArgumentException if position is invalid
     */
    public void insertAt(int data, int position) {
        if (position < 0 || position > this.size) {
            throw new IllegalArgumentException("Invalid position: " + position);
        }
        
        if (position == 0) {
            // Insert at top
            push(data);
            return;
        }
        
        Node newNode = new Node(data);
        Node current = this.top;
        
        // Traverse to the node before the insertion point
        for (int i = 0; i < position - 1; i++) {
            current = current.getNext();
        }
        
        // Insert the new node
        newNode.setNext(current.getNext());
        current.setNext(newNode);
        this.size++;
    }
    
    /**
     * Delete an element at a specific position in the stack.
     * 
     * Position 0 is the top of the stack.
     * Time Complexity: O(n) in worst case
     * 
     * @param position the position to delete from (0 = top)
     * @return the value that was deleted
     * @throws IllegalArgumentException if position is invalid
     */
    public int deleteAt(int position) {
        if (position < 0 || position >= this.size) {
            throw new IllegalArgumentException("Invalid position: " + position);
        }
        
        if (position == 0) {
            // Delete from top
            return pop();
        }
        
        Node current = this.top;
        
        // Traverse to the node before the deletion point
        for (int i = 0; i < position - 1; i++) {
            current = current.getNext();
        }
        
        // Get the data to return
        int data = current.getNext().getData();
        
        // Remove the node
        current.setNext(current.getNext().getNext());
        this.size--;
        
        return data;
    }
    
    /**
     * Display all elements in the stack from top to bottom.
     * 
     * Time Complexity: O(n)
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        
        System.out.print("Stack (top to bottom): ");
        Node current = this.top;
        
        while (current != null) {
            System.out.print(current.getData() + " -> ");
            current = current.getNext();
        }
        
        System.out.println("null");
    }
    
    /**
     * Clear the entire stack.
     * 
     * Time Complexity: O(1) - just reset pointers
     */
    public void clear() {
        this.top = null;
        this.size = 0;
    }
    
    /**
     * Search for an element in the stack.
     * 
     * Returns the position of the element (0 = top), or -1 if not found.
     * Time Complexity: O(n)
     * 
     * @param data the value to search for
     * @return the position of the element, or -1 if not found
     */
    public int search(int data) {
        Node current = this.top;
        int position = 0;
        
        while (current != null) {
            if (current.getData() == data) {
                return position;
            }
            current = current.getNext();
            position++;
        }
        
        return -1;
    }
    
    /**
     * Get element at a specific position without removing it.
     * 
     * Time Complexity: O(n)
     * 
     * @param position the position to get from (0 = top)
     * @return the value at the position
     * @throws IllegalArgumentException if position is invalid
     */
    public int getAt(int position) {
        if (position < 0 || position >= this.size) {
            throw new IllegalArgumentException("Invalid position: " + position);
        }
        
        Node current = this.top;
        
        for (int i = 0; i < position; i++) {
            current = current.getNext();
        }
        
        return current.getData();
    }
    
    /**
     * String representation of the stack.
     * 
     * @return string representation
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Stack[");
        
        Node current = this.top;
        while (current != null) {
            sb.append(current.getData());
            if (current.getNext() != null) {
                sb.append(", ");
            }
            current = current.getNext();
        }
        
        sb.append("]");
        return sb.toString();
    }
}
