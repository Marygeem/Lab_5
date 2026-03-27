public class Flight {
    private int flightID;
    private String destination;
    private BoardingPass boarding_pass;

    public Flight(int flightID, String destination, String seatNumber, String gate){
        this.flightID=flightID;
        this.destination=destination;
        this.boarding_pass= new BoardingPass(seatNumber, gate);
    }
   @Override
    public String toString(){
        return "The destination:  "+destination+boarding_pass.toString();
    }
}
