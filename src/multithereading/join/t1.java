package multithereading.join;

public class t1 extends Thread{
    static Thread mainthread;
    public  void run(){
        try {
            mainthread.join();
            for (int i = 1; i <= 5; i++) {
                System.out.println("current thread:" + i);
            }
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
    public static void main(String[] args){
        mainthread=Thread.currentThread();
    t1 tt1=new t1();
    tt1.start();
    for(int i=1;i<=5;i++){
        System.out.println("main thread!"+i);
    }
    }
}
