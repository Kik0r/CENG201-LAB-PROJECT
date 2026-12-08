// Holds basic details for a single passenger assigned to a flight.
public class Passenger {
    private int passengerId;
    private String name;
    private String flightNumber;
    private String ticketClass;   // Economy, Business, or First
    private int boardingGroup;

    // Constructor to initialize all passenger fields
    public Passenger(int passengerId, String name, String flightNumber, String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    // Getter methods to read private attributes
    public int getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getTicketClass() {
        return ticketClass;
    }

    public int getBoardingGroup() {
        return boardingGroup;
    }

    // Setter methods in case passenger details need to be updated later
    public void setName(String name) {
        this.name = name;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public void setTicketClass(String ticketClass) {
        this.ticketClass = ticketClass;
    }

    public void setBoardingGroup(int boardingGroup) {
        this.boardingGroup = boardingGroup;
    }

    // Formats passenger info nicely for console output
    @Override
    public String toString() {
        return "Passenger[ID=" + passengerId
                + ", Name=" + name
                + ", Flight=" + flightNumber
                + ", Class=" + ticketClass
                + ", Group=" + boardingGroup + "]";
    }
}
