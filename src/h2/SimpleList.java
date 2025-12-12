package h2;

public class SimpleList {
    
    public Node head;

    public SimpleList() {
        // Der Dummy-Kopfknoten
        this.head = new Node(Integer.MIN_VALUE);
    }

    public void append(int newValue) {
        Node newNode = new Node(newValue);
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public boolean insertAfter(int preValue, int newValue) {
        Node current = head.next;
        while (current != null) {
            if (current.value == preValue) {
                Node newNode = new Node(newValue);
                newNode.next = current.next;
                current.next = newNode;
                return true;
            }
            current = current.next;
        }
        return false;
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

    public boolean delete(int value) {
        Node current = head;
        while (current.next != null) {
            if (current.next.value == value) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public Node getFirst() {
        return head.next;
    }
}