package multithereading.interupts;

public class interupts extends Thread{
    public void run(){
       System.out.println(Thread.interrupted());
        System.out.println(Thread.interrupted());
        //System.out.println(Thread.currentThread().isInterrupted());
        try{
            for(int i=1;i<=5;i++){
                System.out.println(i);
                Thread.sleep(1000);

            }
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
    public static void main(String[] args){
        interupts i1=new interupts();
        i1.start();
        i1.interrupt();
    }
}
