package ArrayInputstream.character_inputstream;

import java.io.CharArrayReader;
public class charater {
    public static void main(String [] args)throws Exception{
        char c[]={'q','e','s','t','i','o','n','s'};
        CharArrayReader car=new CharArrayReader(c);
        int x;
        while((x=car.read())!=-1){
            System.out.println((char)x);
        }
        System.out.println("success");
        car.close();


    }
}
