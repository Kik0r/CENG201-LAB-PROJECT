// Custom singly linked list to store passengers assigned to flights.
public class PassengerList {

    // Internal node class for the singly linked list
    private static class Node {
        Passenger data;
        Node next;

        Node(Passenger data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    // Starts with an empty passenger list
    public PassengerList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Adds a new passenger to the end of the list in O(1) time using tail pointer
    public void addPassenger(Passenger p) {
        if (p == null) {
            return;
        }

        Node newNode = new Node(p);

        if (head == null) {
            // First element becomes both head and tail
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // Removes the passenger with the matching ID; returns true if removed
    public boolean removePassenger(int id) {
        if (head == null) {
            return false;
        }

        // Case 1: target passenger is at the head of the list
        if (head.data.getPassengerId() == id) {
            head = head.next;
            if (head == null) {
                // List is now empty, so reset tail too
                tail = null;
            }
            size--;
            return true;
        }

        // Case 2: search through the rest of the list
        Node current = head;
        while (current.next != null) {
            if (current.next.data.getPassengerId() == id) {
                // If we are removing the last node, move tail one step back
                if (current.next == tail) {
                    tail = current;
                }
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }

        return false;
    }

    // Searches for a passenger by ID and returns it (or null if not found)
    public Passenger findPassenger(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.getPassengerId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // Prints all passengers currently stored in the list
    public void printList() {
        if (head == null) {
            System.out.println("Passenger list is empty.");
            return;
        }

        Node current = head;
        int index = 1;
        while (current != null) {
            System.out.println(index + ". " + current.data);
            current = current.next;
            index++;
        }
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Copies linked list elements into a plain array so sorting can work on them
    public Passenger[] toArray() {
        Passenger[] result = new Passenger[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            result[i] = current.data;
            current = current.next;
            i++;
        }
        return result;
    }
}
