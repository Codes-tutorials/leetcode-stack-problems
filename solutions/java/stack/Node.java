/**
 * Node class for Stack implementation
 * 
 * Represents a single node in the stack linked list.
 * Each node contains data and a reference to the next node.
 */
public class Node {
    public int data;
    public Node next;
    
    /**
     * Constructor to create a new node with given data.
     * 
     * @param data the value to store in the node
     */
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
    
    /**
     * Constructor to create a node with data and next reference.
     * 
     * @param data the value to store
     * @param next reference to the next node
     */
    public Node(int data, Node next) {
        this.data = data;
        this.next = next;
    }
    
    /**
     * Get the data stored in this node.
     * 
     * @return the data value
     */
    public int getData() {
        return this.data;
    }
    
    /**
     * Set the data for this node.
     * 
     * @param data the new data value
     */
    public void setData(int data) {
        this.data = data;
    }
    
    /**
     * Get the next node.
     * 
     * @return reference to the next node
     */
    public Node getNext() {
        return this.next;
    }
    
    /**
     * Set the next node.
     * 
     * @param next reference to the next node
     */
    public void setNext(Node next) {
        this.next = next;
    }
    
    /**
     * String representation of the node.
     * 
     * @return string representation
     */
    @Override
    public String toString() {
        return "Node{" + "data=" + data + '}';
    }
}
