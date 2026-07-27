package multithereading.sychronization.staticsynchronisation;

public class Mythread2 extends Thread{
    bookingseats b;
    int seats;
    Mythread2(bookingseats b,int seats){
        this.b=b;
        this.seats=seats;
    }
    public void run(){
        b.bookseats(seats);
    }
}
