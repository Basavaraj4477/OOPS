package custom_exception;
import java.util.*;
public class test {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the id:");
        String id=sc.next();
        System.out.println("enter the password");
        int password=sc.nextInt();
        if(id.equals("admin")){
            if(password == 1234){
                System.out.println("login is successfull");
            }
            else{
                try {
                    custom_exception c = new custom_exception();
                    throw c;
                }
                catch(Exception e){
                    System.out.println("invalid password!");
                }
            }
        }

    }
}
