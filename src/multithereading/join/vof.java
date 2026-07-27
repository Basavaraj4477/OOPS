package multithereading.join;

public class vof extends Thread{
    public void run(){
        try{
            System.out.println("verification officer verifying the document!");
            Thread.sleep(1000);
            System.out.println("verification completed!");
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
