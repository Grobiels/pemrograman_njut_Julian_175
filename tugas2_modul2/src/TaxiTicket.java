public class TaxiTicket {
    public String pName;
    public String sLocation;
    public String dest;
    public double prc;
    private double duration;
    private double speed;

    private static final double MIN_SPEED = 5;
    private static final double MAX_SPEED = 100;

    public TaxiTicket(String passenggerName, String startLocation, String destination, double price, double duration, double speed ){
    this.pName = passenggerName;
    this.sLocation = startLocation;
    this.dest = destination;
    this.prc = price;
    this.duration = duration;
    this.speed = speed;
    }

    public void cS(){
        System.out.println("taxi otw samm, sabar yaww" + dest);
    }
    public void dEd(){
        System.out.println("estimasi perjalanan anda" + duration + "menit");
    }
    public void dR(){
        System.out.println("rute anda adalah : "+ sLocation + "-->" + dest);
    }

    public void sLowDown(double speedReduction){
        speed -= speedReduction;
        if (speed < MIN_SPEED)
            speed = MIN_SPEED;
        duration += speedReduction * 0.5;
        System.out.println("pelan pelan pak supirrrr, kecepatanmu : " + speed + "km/h");
    }

    public void speedUp(double speedIncrease){
        speed += speedIncrease;
        if (speed > MAX_SPEED)
            speed =  MAX_SPEED;
        System.out.println("gaspoll pakkk kecepatanmu :" + speed + "km/h");
    }
    public void dI(){
        System.out.println("nama penumpang : " + pName);
        System.out.println("lokasi awal : " + sLocation);
        System.out.println("tujuan : " + dest) ;
        System.out.println("harga : " + prc);
        System.out.println("harga final :" + (prc + (prc*0.1)));
    }
    public void detailedInfo(){
        dI();
        System.out.println("Duration    : " + duration + "minutes");
        System.out.println("Speed      : " + speed + "km/h");
    }
    public static void main(String[] args){
        TaxiTicket ticket = new TaxiTicket("Julian", "lamongan", "malang", 50.000, 60, 50);

        ticket.detailedInfo();

        ticket.cS();

        ticket.dR();
        ticket.dEd();

        ticket.sLowDown(20);
        ticket.speedUp(15);
    }
}