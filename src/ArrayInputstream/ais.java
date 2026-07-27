package ArrayInputstream;

import java.io.ByteArrayInputStream;

public class ais {
    public static void main(String[] args){
        try{
            byte b[]={'q','e','s','t','i','o','n','s'};
            ByteArrayInputStream bos=new ByteArrayInputStream(b);
            int x;
            while((x=bos.read())!=-1){
                System.out.print((char)x);
            }

        }catch (Exception e){
            System.out.println(e);
        }
    }
}
