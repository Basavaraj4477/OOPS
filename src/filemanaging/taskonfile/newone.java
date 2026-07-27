package filemanaging.taskonfile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.SequenceInputStream;

public class newone {
    public static void main(String[] ars){
        try{
            FileInputStream fin=new FileInputStream("C:\\Users\\User\\Desktop\\Student\\veeresh loves shaik salma.txt");
            FileInputStream fin1=new FileInputStream("C:\\Users\\User\\Desktop\\Student\\New Text Document.txt");
            FileOutputStream fout=new FileOutputStream("C:\\Users\\User\\Desktop\\raju\\result.txt");
            SequenceInputStream seq=new SequenceInputStream(fin,fin1);
            int b;
            while((b=seq.read())!=-1){
                fout.write(b);
            }
            System.out.println("Success!");
            fin.close();
            fin1.close();
            fout.close();
            seq.close();

        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}
