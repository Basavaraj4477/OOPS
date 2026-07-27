package multithereading.sychronization.staticsynchronisation;

import javax.annotation.processing.SupportedSourceVersion;

public class bookingseats {
    static int totalseats=20;
   static synchronized public void bookseats(int seats){
        if(totalseats>=seats){
            System.out.println(seats+"seats booked successfully!");
            totalseats=totalseats-seats;
        }
        else{
            System.out.println("Seats not booked");
            System.out.println("the seats remainings are onlu:"+totalseats);
        }

    }
}
