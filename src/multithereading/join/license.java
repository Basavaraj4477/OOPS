package multithereading.join;

public class license extends Thread {
    static Thread medical;
    static Thread testDrive;
    static Thread vof;
    public void run(){
        System.out.println("license approved!");
    }
    public static void main(String[] args) throws InterruptedException{
        medical m1=new medical();
        m1.start();
        m1.join();
        testDrive t1=new testDrive();
        t1.start();
        t1.join();
        vof v1=new vof();
        v1.start();
        v1.join();
        license l1=new license();
        l1.start();
    }
}
