package custom_exception;
import java.util.*;
public class inv1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the age!");
        int age=sc.nextInt();
        if(age>=21){
            System.out.println("you are eligible to marry");
        }
        else {
            try {
               throw new invalidage("have patience!");
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}
