package piped;

import java.io.ObjectOutput;
import java.io.OutputStream;

public class producer extends Thread {

        OutputStream os;
       public  producer(OutputStream o){
            os=o;
        }
        public void run() {
            int count = 0;
            while (true) {
                try {
                    count++;
                    os.write(count);
                    os.flush();
                    System.out.println("producer" + count);
                    Thread.sleep(1000);
                    System.out.flush();
                } catch (Exception e) {
                }
                ;
            }
        }


}
