public class Main {
public static void main(String[] args){
//    Flight flight= new Flight(123, "China", "mxz07"," 001");
//    System.out.println(flight);
//

//    SmartDevice device=new SmartDevice("Samsung", true);
//    Hub<SmartDevice> hub=new Hub<>();
//    hub.storeDevice(device);
//    hub.statusReport();

 Professor prof=new Professor("Ali Akbar");
 Book book=new Book("SQUAREUP ","Zhang Linghe");
 LibrarySystem libsystem=new LibrarySystem();
 libsystem.checkout(prof,book);
}
}
