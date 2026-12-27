// Custom LIFO stack built with a linked list to keep recent boarding records.
public class BoardingStack {

    // Internal node class for stack elements
    private static class Node {
        BoardingRecord data;
        Node next;

        Node(BoardingRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top; // points to the most recently added record
    private int count;

    public BoardingStack() {
        this.top = null;
        this.count = 0;
    }

    // Pushes a new boarding record onto the top of the stack in O(1) time
    public void push(BoardingRecord record) {
        if (record == null) {
            return;
        }

        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
        count++;
    }

    // Removes and returns the top record in O(1) time (or null if empty)
    public BoardingRecord pop() {
        if (top == null) {
            return null;
        }

        BoardingRecord removed = top.data;
        top = top.next;
        count--;
        return removed;
    }

    // Returns the top record without removing it from the stack
    public BoardingRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    // Prints all records from most recent (top) to oldest (bottom)
    public void printStack() {
        if (top == null) {
            System.out.println("Boarding stack is empty.");
            return;
        }

        Node current = top;
        int index = 1;
        while (current != null) {
            String label = (index == 1) ? " (TOP)" : "";
            System.out.println(index + ". " + current.data + label);
            current = current.next;
            index++;
        }
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    // Returns stack records from top to bottom as an array (used by the GUI)
    public BoardingRecord[] toArray() {
        BoardingRecord[] result = new BoardingRecord[count];
        Node current = top;
        int i = 0;
        while (current != null) {
            result[i] = current.data;
            current = current.next;
            i++;
        }
        return result;
    }
}
