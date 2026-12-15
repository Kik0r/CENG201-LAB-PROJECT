// Main class to run and verify project test scenarios step by step.
public class Main {

    public static void main(String[] args) {
        runTask1();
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
}
