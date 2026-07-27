package piped;

import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class cons extends Thread{
    InputStream in;
    public cons(InputStream i){
        in=i;
    }
    public void run(){
        int x;
        while (true){
            try {
                x = in.read();
                System.out.println("consumer:"+x);
                Thread.sleep(1000);
                System.out.flush();
            }catch (Exception e){
                System.out.println(e);
            }
        }
    }
    public static void main(String[] args)throws Exception{
        PipedInputStream pin=new PipedInputStream();
        PipedOutputStream pout=new PipedOutputStream();
        pout.connect(pin);
        producer p=new producer(pout);
        cons c=new cons(pin);
        p.start();
        c.start();

    }
}
