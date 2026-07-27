package filehandeling_serialization_and_all;

import java.io.FileOutputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class persist  {
    public static void main(String[] args) {
        try {
            FileOutputStream fout = new FileOutputStream("C:\\Users\\User\\Desktop\\Student\\fout.txt");
            ObjectOutputStream out = new ObjectOutputStream(fout);
            student s = new student(12, "sheyam", 600006.00f);
            out.writeObject(s);
            out.flush();
            out.close();
            System.out.println("success");
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
