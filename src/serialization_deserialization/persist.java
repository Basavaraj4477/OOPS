package serialization_deserialization;
import java.io.*;
public class persist {
    public static void main(String[] args) {
        try {
            Student s1 = new Student(1, "ramu", 500000.0f);
            FileOutputStream fout = new FileOutputStream("C:\\Users\\User\\Desktop\\Student\\basavaraj.txt");
            ObjectOutputStream out = new ObjectOutputStream(fout);
            out.writeObject(s1);
            out.flush();
            out.close();
            fout.close();
            System.out.println("Success");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
