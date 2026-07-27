package Methods;
import java.util.Scanner;
public class positiveornegative {
     void posorneg(int n){
        if(n>0)
            System.out.println("positive number");
        else
            System.out.println("Negative number:");
    }
    public static void main(String[] args){
         positiveornegative p=new positiveornegative();
        Scanner sc=new Scanner(System.in);

        for(int i=1;i<=4;i++){
            System.out.println("enter the number you want to check wether it is positive or negative~!");
            int n=sc.nextInt();
            p.posorneg(n);
            System.out.println("--------------------");
        }

    }
}
