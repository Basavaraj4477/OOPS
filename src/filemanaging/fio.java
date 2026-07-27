package filemanaging;

import java.io.FileInputStream;
import java.io.FileReader;

public class fio {
    public static void main(String[] args) {
        //try{
           /* FileInputStream fin=new FileInputStream("C:\\Users\\User\\Desktop\\raju\\ramu.txt");
            byte b[]=new byte[fin.available()];
            fin.read(b);
            String str=new String(b);
            System.out.println(str);

        }
        catch (Exception e){
            System.out.println(e);
        } */
        try {
            FileReader fr = new FileReader("C:\\Users\\User\\Desktop\\raju\\ramu.txt");
            int x;
            /*
            do {
                x = fr.read();
                if (x != -1)
                    System.out.print((char)x);
            } while (x != -1);
            */
            while((x=fr.read()) !=-1){
                System.out.print((char)x);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    }
