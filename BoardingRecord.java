// Represents a completed or dropped boarding record stored in the stack.
public class BoardingRecord {
    private int passengerId;
    private String flightNumber;
    private long requestTime; // timestamp when the boarding record was created

    // Constructor to initialize a boarding record
    public BoardingRecord(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // Getter methods
    public int getPassengerId() {
        return passengerId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getRequestTime() {
        return requestTime;
    }

    // Formats the record for console printing
    @Override
    public String toString() {
        return "BoardingRecord[PassengerID=" + passengerId
                + ", Flight=" + flightNumber
                + ", Time=" + requestTime + "]";
    }
}
