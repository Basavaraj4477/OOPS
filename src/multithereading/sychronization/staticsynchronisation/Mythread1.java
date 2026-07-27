package multithereading.sychronization.staticsynchronisation;

public class Mythread1 extends Thread{
    int seats;
    bookingseats b;

     Mythread1(bookingseats b,int seats){
        this.b=b;
        this.seats=seats;
    }
    public void run(){
        b.bookseats(seats);
    }
}
