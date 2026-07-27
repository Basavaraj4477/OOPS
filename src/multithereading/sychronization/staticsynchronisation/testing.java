package multithereading.sychronization.staticsynchronisation;

public class testing {
    public static void main(String[] args){
        bookingseats b1=new bookingseats();
        Mythread1 m1=new Mythread1(b1,8);
        m1.start();
        Mythread2 m2=new Mythread2(b1,3);
        m2.start();
        bookingseats b2=new bookingseats();
        Mythread1 m3=new Mythread1(b2,8);
        m3.start();
        Mythread2 m4=new Mythread2(b2,3);
        m4.start();
    }
}
