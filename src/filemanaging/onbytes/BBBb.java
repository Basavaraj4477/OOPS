package filemanaging.onbytes;

import java.io.ByteArrayOutputStream;

public class BBBb {
    public static void main(String[] args){
        try{
            //byte b[]={'b','a','s','a','v','a'};
            ByteArrayOutputStream bos=new ByteArrayOutputStream(20);
            //String s=new String(bos.readAllBytes());
            //System.out.println(bos.markSupported());
            /*int x;
            //while((x=bos.read())!=-1){
            System.out.print((char)x);
            }*/
            bos.write('a');
            bos.write('v');
            bos.write('n');
            bos.write('i');
            bos.write('s');
            byte[] b=bos.toByteArray();
            for(byte x:b){
                System.out.print((char)x );
            }


        }
        catch (Exception e){
            System.out.println(e);
        }

    }
}
