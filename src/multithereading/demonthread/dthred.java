package multithereading.demonthread;

public class dthred extends Thread{
    public void run(){
        System.out.println(Thread.currentThread().isDaemon());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getPriority());
        System.out.println(Thread.currentThread().getPriority());
    }
    public static void  main(String[] args){
        dthred td=new dthred();
        td.setDaemon(true);
        td.start();
        System.out.println(Thread.currentThread().getName());
        System.out.println(td.getPriority());
        td.setPriority(6);
    }
}
