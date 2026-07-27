package multithereading.multitaskbymultithreads;

public class test extends Thread{
    public void run(){
        System.out.println("playing audio "+Thread.currentThread().getName());
    }
public static void main(String[] args){
        System.out.println("hello");
        System.out.println(Thread.currentThread().getName());
        Thread.currentThread().setName("sunny");
    test t5=new test();
    t5.setName("ranga");
    t5.start();
    test t6=new test();
    t6.setName("manga");
    t6.start();
    System.out.println(Thread.currentThread().isAlive());
}
}
