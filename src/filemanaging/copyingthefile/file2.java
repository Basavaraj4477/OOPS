package filemanaging.copyingthefile;

import java.io.FileOutputStream;

public class file2 {
    public static void main(String[] args) {
        try {
            FileOutputStream fout = new FileOutputStream("C:\\Users\\User\\Desktop\\raju\\file1.txt");
            String s1 = "JAVA is EASY";
            byte[] b = s1.getBytes();
            fout.write(b);
        }
catch (Exception e){
            System.out.println(e);
}
    }
}
