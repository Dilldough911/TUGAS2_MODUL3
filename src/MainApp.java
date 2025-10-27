/**
 * Abstract superclass representing a general ticket.
 * It contains basic information such as passenger name,
 * start location, destination, and price.
 */
abstract class Ticket {
    protected String passengerName;
    protected String startLocation;
    protected String destination;
    protected double price;

    /**
     * Constructs a Ticket object with given details.
     * @param passengerName name of the passenger
     * @param startLocation starting point of the trip
     * @param destination destination of the trip
     * @param price base price of the ticket
     */
    public Ticket(String passengerName, String startLocation, String destination, double price) {
        this.passengerName = passengerName;
        this.startLocation = startLocation;
        this.destination = destination;
        this.price = price;
    }

    /** Abstract method to display ticket information. */
    public abstract void displayInfo();
}

/**
 * Interface defining operational features such as checking status,
 * displaying route, and estimated duration.
 */
interface Operational {
    /** Displays current operational status. */
    void checkStatus();

    /** Displays estimated duration of the trip. */
    void displayEstimatedDuration();

    /** Displays the route from start to destination. */
    void displayRoute();
}

/**
 * Represents a parameter object containing ticket information.
 */
class TicketInfo {
    String passengerName;
    String startLocation;
    String destination;
    double price;

    /**
     * Constructs a TicketInfo object.
     * @param passengerName name of passenger
     * @param startLocation starting point
     * @param destination destination point
     * @param price base ticket price
     */
    public TicketInfo(String passengerName, String startLocation, String destination, double price) {
        this.passengerName = passengerName;
        this.startLocation = startLocation;
        this.destination = destination;
        this.price = price;
    }
}

/**
 * Represents a Taxi Ticket that extends Ticket and implements Operational.
 * Includes methods for displaying information and calculating total price.
 */
class TaxiTicket extends Ticket implements Operational {
    private static final double TAX_RATE = 0.1; // Replace Magic Number

    /**
     * Constructs a TaxiTicket using TicketInfo parameter object.
     * @param info TicketInfo object containing ticket details
     */
    public TaxiTicket(TicketInfo info) {
        super(info.passengerName, info.startLocation, info.destination, info.price);
    }

    @Override
    public void checkStatus() {
        System.out.println("Taxi is currently available.");
    }

    @Override
    public void displayEstimatedDuration() {
        System.out.println("Estimated duration: 25 minutes.");
    }

    @Override
    public void displayRoute() {
        System.out.println("Route: " + startLocation + " to " + destination);
    }

    /**
     * Calculates the final price including tax.
     * @return final price after applying tax
     */
    public double calculateFinalPrice() {
        return price + (price * TAX_RATE);
    }

    @Override
    public void displayInfo() {
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Start Location  : " + startLocation);
        System.out.println("Destination     : " + destination);
        System.out.println("Final Price     : " + calculateFinalPrice());
    }
}

/**
 * Represents a Train Ticket that extends Ticket and implements Operational.
 */
class TrainTicket extends Ticket implements Operational {
    private static final double SERVICE_FEE = 0.05; // 5% service charge

    /**
     * Constructs a TrainTicket using TicketInfo parameter object.
     * @param info TicketInfo object containing ticket details
     */
    public TrainTicket(TicketInfo info) {
        super(info.passengerName, info.startLocation, info.destination, info.price);
    }

    @Override
    public void checkStatus() {
        System.out.println("Train is scheduled and on time.");
    }

    @Override
    public void displayEstimatedDuration() {
        System.out.println("Estimated duration: 2 hours 30 minutes.");
    }

    @Override
    public void displayRoute() {
        System.out.println("Route: " + startLocation + " to " + destination);
    }

    /**
     * Calculates final price including service fee.
     * @return final ticket price after service fee
     */
    public double calculateFinalPrice() {
        return price + (price * SERVICE_FEE);
    }

    @Override
    public void displayInfo() {
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Start Location  : " + startLocation);
        System.out.println("Destination     : " + destination);
        System.out.println("Final Price     : " + calculateFinalPrice());
    }
}

/**
 * Main class for running the TaxiTicket and TrainTicket program.
 */
public class MainApp {
    /**
     * Main entry point of the program.
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        TicketInfo taxiInfo = new TicketInfo("Andi", "Malang", "Surabaya", 150000);
        TaxiTicket taxi = new TaxiTicket(taxiInfo);

        TicketInfo trainInfo = new TicketInfo("Furhan", "Jakarta", "Bandung", 120000);
        TrainTicket train = new TrainTicket(trainInfo);

        // Taxi Ticket Info
        taxi.checkStatus();
        taxi.displayEstimatedDuration();
        taxi.displayRoute();
        taxi.displayInfo();

        System.out.println("---------------------------");

        // Train Ticket Info
        train.checkStatus();
        train.displayEstimatedDuration();
        train.displayRoute();
        train.displayInfo();
    }
}
