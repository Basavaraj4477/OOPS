package abstraction;
import java.util.*;
public class calcutlation {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        calculator c=new calculator();
       while(true){
           System.out.println("enter your choice \n 1.addition \n 2.substraction \n 3.multiplication \n 4.division");
           int choice=sc.nextInt();
           switch (choice){
               case 1:
                  int addition= c.addition(a,b);
                   System.out.println("the additon of a and b is :"+addition);
                   break;
               case 2:
                   int substraction= c.substraction(a,b);
                   System.out.println("the substraction of a and b is :"+substraction);
                   break;
               case 3:
                   int multiplication= c.multiplication(a,b);
                   System.out.println("the multiplication of a and b is :"+multiplication);
                   break;
               case 4:
                   int division= c.division(a,b);
                   System.out.println("the division of a and b is :"+division);
                   System.exit(0);
                   break;
               default:
                   System.out.println("invalid choice!");
                   break;
           }
       }

    }
}
