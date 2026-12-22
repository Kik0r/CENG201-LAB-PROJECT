// Represents a boarding request waiting in the queue.
public class BoardingRequest {
    private int passengerId;
    private String flightNumber;
    private long requestTime; // timestamp in milliseconds (or logical time)

    // Constructor to create a new boarding request
    public BoardingRequest(int passengerId, String flightNumber, long requestTime) {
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

    // Formats request info for console display
    @Override
    public String toString() {
        return "BoardingRequest[PassengerID=" + passengerId
                + ", Flight=" + flightNumber
                + ", Time=" + requestTime + "]";
    }
}
