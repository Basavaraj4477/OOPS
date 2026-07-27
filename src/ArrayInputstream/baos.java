package ArrayInputstream;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;

public class baos {
    public static void main(String[] args) {
        try{
            ByteArrayOutputStream bos=new ByteArrayOutputStream(15);
            bos.write('a');
            bos.write('b');
            bos.write('c');
            bos.write('d');
            bos.write('e');
            bos.close();
            bos.writeTo(new FileOutputStream("C:\\Users\\User\\Desktop\\Student\\source1.txt"));
            System.out.println("sucess");
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
