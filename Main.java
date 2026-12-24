// Main class to run and verify project test scenarios step by step.
public class Main {

    public static void main(String[] args) {
        runTask1();
        System.out.println();
        runTask2();
        System.out.println();
        runTask3();
    }

    // Task 1: PassengerList (Singly Linked List) test scenario
    private static void runTask1() {
        System.out.println("==========================================");
        System.out.println("TASK 1: PASSENGER LIST (LINKED LIST TEST)");
        System.out.println("==========================================");

        PassengerList list = new PassengerList();

        // 1. Add 5 passengers
        System.out.println("\n--- Adding 5 passengers ---");
        list.addPassenger(new Passenger(101, "Ahmet Yilmaz", "TK1923", "Business", 2));
        list.addPassenger(new Passenger(102, "Elif Kaya", "TK1923", "First", 1));
        list.addPassenger(new Passenger(103, "Mehmet Demir", "TK2045", "Economy", 3));
        list.addPassenger(new Passenger(104, "Zeynep Arslan", "TK1923", "Economy", 4));
        list.addPassenger(new Passenger(105, "Can Ozturk", "TK2045", "Business", 2));
        list.printList();

        // 2. Remove one passenger by ID
        int removeId = 103;
        System.out.println("\n--- Removing passenger with ID " + removeId + " ---");
        boolean removed = list.removePassenger(removeId);
        if (removed) {
            System.out.println("Passenger " + removeId + " was removed successfully.");
        } else {
            System.out.println("Passenger " + removeId + " not found.");
        }

        // 3. Search for one passenger by ID
        int searchId = 104;
        System.out.println("\n--- Searching for passenger with ID " + searchId + " ---");
        Passenger found = list.findPassenger(searchId);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Passenger " + searchId + " not found.");
        }

        // 4. Print the final passenger list
        System.out.println("\n--- Final Passenger List (Total: " + list.getSize() + ") ---");
        list.printList();
    }

    // Task 2: BoardingQueue (FIFO Queue) test scenario
    private static void runTask2() {
        System.out.println("==========================================");
        System.out.println("TASK 2: BOARDING QUEUE (FIFO QUEUE TEST)");
        System.out.println("==========================================");

        BoardingQueue queue = new BoardingQueue();

        // 1. Add 8 boarding requests
        System.out.println("\n--- Adding 8 boarding requests ---");
        queue.enqueue(new BoardingRequest(101, "TK1923", 1766570100L));
        queue.enqueue(new BoardingRequest(102, "TK1923", 1766570115L));
        queue.enqueue(new BoardingRequest(103, "TK2045", 1766570130L));
        queue.enqueue(new BoardingRequest(104, "TK1923", 1766570145L));
        queue.enqueue(new BoardingRequest(105, "TK2045", 1766570160L));
        queue.enqueue(new BoardingRequest(106, "TK1923", 1766570175L));
        queue.enqueue(new BoardingRequest(107, "TK3010", 1766570190L));
        queue.enqueue(new BoardingRequest(108, "TK2045", 1766570205L));
        System.out.println("Queue size: " + queue.size());
        queue.printQueue();

        // 2. Process (dequeue) 3 passengers in FIFO order
        System.out.println("\n--- Processing (dequeue) 3 boarding requests ---");
        for (int i = 1; i <= 3; i++) {
            BoardingRequest processed = queue.dequeue();
            System.out.println("Processed #" + i + ": " + processed);
        }

        // 3. Print the remaining queue
        System.out.println("\n--- Remaining Boarding Queue (Total: " + queue.size() + ") ---");
        queue.printQueue();
    }

    // Task 3: BoardingStack (LIFO Stack) test scenario
    private static void runTask3() {
        System.out.println("==========================================");
        System.out.println("TASK 3: BOARDING RECORD STACK (LIFO TEST)");
        System.out.println("==========================================");

        BoardingStack stack = new BoardingStack();

        // 1. Add (push) 5 boarding records
        System.out.println("\n--- Pushing 5 boarding records ---");
        stack.push(new BoardingRecord(101, "TK1923", 1766570500L));
        stack.push(new BoardingRecord(102, "TK1923", 1766570520L));
        stack.push(new BoardingRecord(103, "TK2045", 1766570540L));
        stack.push(new BoardingRecord(104, "TK1923", 1766570560L));
        stack.push(new BoardingRecord(105, "TK2045", 1766570580L));
        System.out.println("Stack size: " + stack.size());
        stack.printStack();

        // Check peek() before popping
        System.out.println("\n--- Peeking at the top record ---");
        System.out.println("Top record: " + stack.peek());

        // 2. Process (pop) 2 records in LIFO order
        System.out.println("\n--- Popping 2 boarding records ---");
        for (int i = 1; i <= 2; i++) {
            BoardingRecord popped = stack.pop();
            System.out.println("Popped #" + i + ": " + popped);
        }

        // 3. Print the remaining stack
        System.out.println("\n--- Remaining Boarding Stack (Total: " + stack.size() + ") ---");
        stack.printStack();
    }
}
