package multithereading.sychronization;

public class SeatBooking extends Thread {
    static MovieBooking b;
    int tickets;
    public void run(){
        b.Bookticket(tickets);
    }
    public static void main(String[] args){
       b=new MovieBooking();
     SeatBooking basavaraj=new SeatBooking();
     basavaraj.tickets=9;
     System.out.println(basavaraj.getName());
     basavaraj.setName("basavaraj");
     basavaraj.start();
        SeatBooking sharanu=new SeatBooking();
        sharanu.tickets=5;
        sharanu.setName("sharanu");
        sharanu.start();

    }
}
