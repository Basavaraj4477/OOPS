package exception.ex01;
import java.io.FileReader;
import java.io.FileNotFoundException;
public class exception {
    void function() throws FileNotFoundException{
        FileReader f=new FileReader("rana.txt");
    }
    public static void main(String[] args){
        exception e=new exception();
        try{
            e.function();
        }
        catch(Exception e1){
             String ss=e1.getMessage();
            System.out.println(ss);
        }
    }
}
