package h2;

public class SimpleList {
    Node head;
    
    public SimpleList() {
        this.head = new Node(Integer.MIN_VALUE);
    }
    
    public Node getFirst() {
        return head.next;
    }
    
    public Node getLast() {
        if (head.next == null) {
            return null;
        }
        Node current = head.next;
        while (current.next != null) {
            current = current.next;
        }
        return current;
    }
    
    public void append(int newValue) {
        Node newNode = new Node(newValue);
        
        if (head.next == null) {
            head.next = newNode;
        } else {
            Node last = getLast();
            last.next = newNode;
        }
    }
    
    public Node findFirst(int value) {
        Node current = head.next;
        while (current != null) {
            if (current.value == value) {
                return current;
            }
            current = current.next;
        }
        return null;
    }
    
    public boolean insertAfter(int preValue, int newValue) {
        Node preNode = findFirst(preValue);
        
        if (preNode == null) {
            return false;
        }
        
        Node newNode = new Node(newValue);
        newNode.next = preNode.next;
        preNode.next = newNode;
        
        return true;
    }
    
    public boolean delete(int value) {
        if (head.next == null) {
            return false;
        }
        
        if (head.next.value == value) {
            head.next = head.next.next;
            return true;
        }
        
        Node current = head.next;
        while (current.next != null) {
            if (current.next.value == value) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        
        return false;
    }
}
