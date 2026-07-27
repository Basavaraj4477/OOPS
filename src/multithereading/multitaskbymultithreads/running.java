package multithereading.multitaskbymultithreads;

public class running {
    public static void main(String[] args){
        test t1=new test();
        t1.start();
        test2 t2=new test2();
        t2.start();
        test3 t3=new test3();
        t3.start();
        test4 t4=new test4();
        t4.start();
    }
}
