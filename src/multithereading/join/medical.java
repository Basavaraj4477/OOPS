package multithereading.join;

public class medical extends Thread {
    public void run(){
        try{
         System.out.println("medical testing is going on!");
         Thread.sleep(1000);
            System.out.println("medical completed");
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}

