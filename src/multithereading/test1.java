package multithereading;
public class test1 implements Runnable{
    @Override
    public void run(){
        System.out.println("task assigning!");
    }
    public static void main(String[] args){
        test1 t1=new test1();
        Thread th=new Thread(t1);
        th.start();

    }
}
