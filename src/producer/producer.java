package producer;
import java.util.*;
import java.io.OutputStream;

public class producer extends Thread{
    OutputStream os;
    public producer(OutputStream o){
        os=o;
    }
    public void run(){
        int count=1;

            while(true){
                try{
                os.write(count);
                os.flush();
                System.out.println("producer:"+count);
                    System.out.flush();
                count++;
            }catch (Exception e){};
        }

    }
}
