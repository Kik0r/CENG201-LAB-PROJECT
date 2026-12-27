// Custom FIFO queue built with linked nodes to hold waiting boarding requests.
public class BoardingQueue {

    // Internal node class for the queue
    private static class Node {
        BoardingRequest data;
        Node next;

        Node(BoardingRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front; // first request in line (removed next)
    private Node rear;  // last request in line (new requests go here)
    private int count;

    public BoardingQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    // Adds a boarding request to the back of the queue in O(1) time
    public void enqueue(BoardingRequest request) {
        if (request == null) {
            return;
        }

        Node newNode = new Node(request);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // Removes and returns the request at the front of the queue in O(1) time
    public BoardingRequest dequeue() {
        if (front == null) {
            return null;
        }

        BoardingRequest first = front.data;
        front = front.next;

        // If the queue is now empty, clear rear as well
        if (front == null) {
            rear = null;
        }
        count--;
        return first;
    }

    // Returns how many requests are waiting in the queue
    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    // Prints all waiting requests from front to rear
    public void printQueue() {
        if (front == null) {
            System.out.println("Boarding queue is empty.");
            return;
        }

        Node current = front;
        int index = 1;
        while (current != null) {
            System.out.println(index + ". " + current.data);
            current = current.next;
            index++;
        }
    }

    // Returns waiting requests as an array (used by the GUI to display the queue)
    public BoardingRequest[] toArray() {
        BoardingRequest[] result = new BoardingRequest[count];
        Node current = front;
        int i = 0;
        while (current != null) {
            result[i] = current.data;
            current = current.next;
            i++;
        }
        return result;
    }
}
