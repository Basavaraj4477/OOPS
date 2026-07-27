package multithereading.interthread;

public class testing {
    public static void main(String[] args) throws InterruptedException{
        moneycollection mc=new moneycollection();
        mc.start();
synchronized (mc){
    mc.wait();
    System.out.println("total amount "+mc.total_amount+"rs");
}
    }
}
