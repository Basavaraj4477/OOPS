package filehandeling_serialization_and_all;

import java.io.FileInputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;

public class deserialization {
    public static void main(String[] args){
        try {
            FileInputStream fin = new FileInputStream("C:\\Users\\User\\Desktop\\Student\\fout.txt");
            ObjectInputStream oin = new ObjectInputStream(fin);
            student s;
            s = (student) oin.readObject();
            System.out.println(s);
            oin.close();
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
