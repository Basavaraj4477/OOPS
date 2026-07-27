package c3;
import java.util.*;
public class main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("what you want to buy \n 1.laptop \n 2.phone");
        int choice=sc.nextInt();
       flipkart f=new flipkart();
       electronics os=f.wanttobuy(choice);
       if(os instanceof laptop){
           System.out.println("laptop is purchased");
       }
       else if(os instanceof phone){
           System.out.println("phone is purchased");
       }
       else{
           System.out.println("please enter the correct option is purchased");
       }
    }
}
