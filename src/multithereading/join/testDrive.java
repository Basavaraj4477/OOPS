package multithereading.join;

public class testDrive extends Thread{
    public void run(){
        try {
            System.out.println("Driving test is going on!");
            Thread.sleep(1000);
            System.out.println("Driving test is completed!");
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
