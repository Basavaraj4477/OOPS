package multithereading.interthread;

public class moneycollection extends Thread {
    int total_amount=0;
   public void run(){
       synchronized (this) {
           for (int i = 1; i <= 10; i++) {
               total_amount = total_amount + 100;
           }
           this.notify();
       }
    }

}
