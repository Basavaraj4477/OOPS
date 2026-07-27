package multithereading.sychronization;

public class MovieBooking {
    int total_tickets=10;
    public void Bookticket(int tickets){
        synchronized(this) {
            if (total_tickets >= tickets) {
                System.out.println(Thread.currentThread().getName() + " your " + tickets + " tickets booked successfully!");
                total_tickets = total_tickets - tickets;
                System.out.println("total tickets available are!" + total_tickets);
            } else {
                System.out.println(Thread.currentThread().getName() + " your " + "tickets not booked successfully");
                System.out.println("the avialable tickets are:" + total_tickets);
            }
        }
    }
}
