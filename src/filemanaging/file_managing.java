package filemanaging;

import java.io.FileOutputStream;

public class file_managing {
    public static void main(String[] args) throws Exception{
        FileOutputStream fos=new FileOutputStream("C:\\Users\\User\\Desktop\\raju\\ramu.txt");
        String name="learn programming";
        byte[] b=name.getBytes();
        fos.write(b);
        String name1="Basavaraj anchesugur learning programming";
        byte[] b1=name1.getBytes();
        fos.write(b1,6,b1.length-6);


fos.close();
    }
}
