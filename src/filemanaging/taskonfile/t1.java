package filemanaging.taskonfile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

public class t1 {
    public static void main(String[] args){
        try{
            FileInputStream fin=new FileInputStream("C:\\Users\\User\\Desktop\\Student\\veeresh loves shaik salma.txt");
            FileOutputStream fout=new FileOutputStream("C:\\Users\\User\\Desktop\\Student\\New Text Document.txt");
            int b;
            while((b=fin.read())!=-1){
                if(b>=65 && b<=90) fout.write(b+32);
                else fout.write(b);
            }
            System.out.println("Sucess");
            fin.close();
            fout.close();
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}
