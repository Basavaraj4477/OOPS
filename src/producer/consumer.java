package producer;


import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class consumer extends Thread{
    InputStream is;
    public consumer(InputStream i){
        is=i;
    }
    public void run(){
        try{
            int x;
            while(true){
                x=is.read();
                System.out.println("consumer:"+x);
                System.out.flush();
            }
        }catch (Exception e){};
    }
    public static void main(String[] args)throws Exception{
        PipedInputStream pin=new PipedInputStream();
        PipedOutputStream pos=new PipedOutputStream();
        pos.connect(pin);
        producer p=new producer(pos);
        consumer c=new consumer(pin);
        p.start();
        c.start();


    }
}
