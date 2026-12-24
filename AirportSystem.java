// Integrates PassengerList, BoardingQueue, BoardingStack, and custom Merge Sort.
public class AirportSystem {
    private PassengerList passengerList;
    private BoardingQueue boardingQueue;
    private BoardingStack boardingStack;

    public AirportSystem() {
        this.passengerList = new PassengerList();
        this.boardingQueue = new BoardingQueue();
        this.boardingStack = new BoardingStack();
    }

    // Adds a registered passenger to the linked list
    public void addPassenger(Passenger passenger) {
        passengerList.addPassenger(passenger);
    }

    // Removes a passenger by ID from the linked list
    public boolean removePassenger(int id) {
        return passengerList.removePassenger(id);
    }

    // Finds a passenger by ID in the linked list
    public Passenger findPassenger(int id) {
        return passengerList.findPassenger(id);
    }

    // Enqueues a new boarding request
    public void addBoardingRequest(BoardingRequest request) {
        boardingQueue.enqueue(request);
    }

    // Pushes a boarding record onto the stack
    public void addBoardingRecord(BoardingRecord record) {
        boardingStack.push(record);
    }

    // Dequeues the next waiting request, checks passenger info, and records it on the stack
    public BoardingRecord processBoardingRequest() {
        BoardingRequest request = boardingQueue.dequeue();
        if (request == null) {
            System.out.println("No boarding requests to process.");
            return null;
        }

        // Look up passenger details from the linked list if registered
        Passenger passenger = passengerList.findPassenger(request.getPassengerId());

        // Move processed request into the LIFO record stack
        BoardingRecord record = new BoardingRecord(
                request.getPassengerId(),
                request.getFlightNumber(),
                request.getRequestTime()
        );
        boardingStack.push(record);

        if (passenger != null) {
            System.out.println("Processed boarding for " + passenger.getName()
                    + " (ID=" + passenger.getPassengerId()
                    + ", Class=" + passenger.getTicketClass()
                    + ", Flight=" + request.getFlightNumber() + ")");
        } else {
            System.out.println("Processed boarding request: " + request);
        }

        return record;
    }

    // Print methods for each part of the system
    public void printPassengerList() {
        System.out.println("--- Registered Passengers (Total: " + passengerList.getSize() + ") ---");
        passengerList.printList();
    }

    public void printBoardingQueue() {
        System.out.println("--- Waiting Boarding Queue (Total: " + boardingQueue.size() + ") ---");
        boardingQueue.printQueue();
    }

    public void printBoardingStack() {
        System.out.println("--- Completed / Dropped Boarding Stack (Total: " + boardingStack.size() + ") ---");
        boardingStack.printStack();
    }

    // Prints the full current state of list, queue, and stack
    public void printSystemState() {
        printPassengerList();
        System.out.println();
        printBoardingQueue();
        System.out.println();
        printBoardingStack();
    }

    // Returns a new array of passengers sorted by ticketClass using Merge Sort
    public Passenger[] sortPassengersByTicketClass() {
        Passenger[] passengers = passengerList.toArray();
        if (passengers.length > 1) {
            mergeSort(passengers, 0, passengers.length - 1);
        }
        return passengers;
    }

    // Sorts and prints passengers in priority order (First -> Business -> Economy)
    public void printSortedPassengersByTicketClass() {
        System.out.println("--- Passengers Sorted by Ticket Class (Merge Sort) ---");
        Passenger[] sorted = sortPassengersByTicketClass();
        if (sorted.length == 0) {
            System.out.println("No passengers to sort.");
            return;
        }
        for (int i = 0; i < sorted.length; i++) {
            System.out.println((i + 1) + ". " + sorted[i]);
        }
    }

    // Recursive Merge Sort implementation (O(n log n) in all cases)
    private void mergeSort(Passenger[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    // Merges two sorted halves back into arr while keeping order stable
    private void merge(Passenger[] arr, int left, int mid, int right) {
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        Passenger[] leftArr = new Passenger[leftSize];
        Passenger[] rightArr = new Passenger[rightSize];

        for (int i = 0; i < leftSize; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < rightSize; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < leftSize && j < rightSize) {
            if (comparePriority(leftArr[i], rightArr[j]) <= 0) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // Copy any leftover elements
        while (i < leftSize) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }
        while (j < rightSize) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    // Compares two passengers by ticketClass first, then by boardingGroup
    private int comparePriority(Passenger a, Passenger b) {
        int rankA = getClassPriority(a.getTicketClass());
        int rankB = getClassPriority(b.getTicketClass());

        if (rankA != rankB) {
            return rankA - rankB;
        }
        return a.getBoardingGroup() - b.getBoardingGroup();
    }

    // Assigns numeric rank so First comes before Business, and Business before Economy
    private int getClassPriority(String ticketClass) {
        if (ticketClass == null) {
            return 4;
        }
        if (ticketClass.equalsIgnoreCase("First")) {
            return 1;
        } else if (ticketClass.equalsIgnoreCase("Business")) {
            return 2;
        } else if (ticketClass.equalsIgnoreCase("Economy")) {
            return 3;
        }
        return 4;
    }

    // Getters for the underlying data structures
    public PassengerList getPassengerList() {
        return passengerList;
    }

    public BoardingQueue getBoardingQueue() {
        return boardingQueue;
    }

    public BoardingStack getBoardingStack() {
        return boardingStack;
    }
}
