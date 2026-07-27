package filemanaging.copyingthefile;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class file1 {
    public static void main(String[] args){

        try {

            // Step 1: Write into file1
            FileOutputStream fout =
                    new FileOutputStream("C:\\Users\\User\\Desktop\\raju\\file1.txt");

            String s1 = "JAVA IS EASY";
            byte[] b = s1.getBytes();
            fout.write(b);
            fout.close();

            // Step 2: Copy file1 -> file2
            FileInputStream fin =
                    new FileInputStream("C:\\Users\\User\\Desktop\\raju\\file1.txt");

            FileOutputStream fout2 =
                    new FileOutputStream("C:\\Users\\User\\Desktop\\raju\\file2.txt");

            int x;
            while((x = fin.read()) != -1){

                if(x >= 65 && x <= 90)
                    fout2.write(x + 32);  // convert to lowercase
                else
                    fout2.write(x);       // write single character
            }

            fin.close();
            fout2.close();

            System.out.println("Success");

        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}