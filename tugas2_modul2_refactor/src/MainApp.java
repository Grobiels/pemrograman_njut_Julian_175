// ========== Extract Interface ==========
interface Operational {
    void checkStatus();
    void displayEstimatedDuration();
    void displayRoute();
}

// ========== Extract Superclass ==========
abstract class Ticket {
    protected String passengerName;
    protected String startLocation;
    protected String destination;
    protected double price;

    public Ticket(String passengerName, String startLocation, String destination, double price) {
        this.passengerName = passengerName;
        this.startLocation = startLocation;
        this.destination = destination;
        this.price = price;
    }

    public abstract void displayInfo();
}

// ========== Introduce Parameter Object ==========
class TicketInfo {
    private String passengerName;
    private String startLocation;
    private String destination;
    private double price;
    private double duration;
    private double speed;

    public TicketInfo(String passengerName, String startLocation, String destination,
                      double price, double duration, double speed) {
        this.passengerName = passengerName;
        this.startLocation = startLocation;
        this.destination = destination;
        this.price = price;
        this.duration = duration;
        this.speed = speed;
    }

    public String getPassengerName() { return passengerName; }
    public String getStartLocation() { return startLocation; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }
    public double getDuration() { return duration; }
    public double getSpeed() { return speed; }
}

// ========== Subclass TaxiTicket ==========
class TaxiTicket extends Ticket implements Operational {
    private static final double TAX_RATE = 0.1; // Introduce Constant
    private static final double MIN_SPEED = 5;
    private static final double MAX_SPEED = 100;

    private double duration;
    private double speed;

    public TaxiTicket(TicketInfo info) {
        super(info.getPassengerName(), info.getStartLocation(), info.getDestination(), info.getPrice());
        this.duration = info.getDuration();
        this.speed = info.getSpeed();
    }

    // Extract Method → hitung harga final
    public double calculateFinalPrice() {
        return price + (price * TAX_RATE);
    }

    @Override
    public void checkStatus() {
        System.out.println("Taxi on the way to " + destination);
    }

    @Override
    public void displayEstimatedDuration() {
        System.out.println("Estimated duration : " + duration + " minutes");
    }

    @Override
    public void displayRoute() {
        System.out.println("Route : " + startLocation + " --> " + destination);
    }

    @Override
    public void displayInfo() {
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Start Location : " + startLocation);
        System.out.println("Destination : " + destination);
        System.out.println("Base Price : " + price);
        System.out.println("Final Price : " + calculateFinalPrice());
    }

    public void detailedInfo() {
        displayInfo();
        System.out.println("Duration : " + duration + " minutes");
        System.out.println("Speed : " + speed + " km/h");
    }

    public void slowDown(double speedReduction) {
        speed -= speedReduction;
        if (speed < MIN_SPEED)
            speed = MIN_SPEED;
        duration += speedReduction * 0.5;
        System.out.println("Pelan-pelan pak supir! Kecepatanmu : " + speed + " km/h");
    }

    public void speedUp(double speedIncrease) {
        speed += speedIncrease;
        if (speed > MAX_SPEED)
            speed = MAX_SPEED;
        System.out.println("Gaspolll pak supir! Kecepatanmu : " + speed + " km/h");
    }
}

// ========== Move Method: MainApp ==========
public class MainApp {
    public static void main(String[] args) {
        TicketInfo info = new TicketInfo("Julian", "Lamongan", "Malang", 50000, 60, 50);
        TaxiTicket ticket = new TaxiTicket(info);

        ticket.detailedInfo();
        ticket.checkStatus();
        ticket.displayRoute();
        ticket.displayEstimatedDuration();

        ticket.slowDown(20);
        ticket.speedUp(15);
    }
}
