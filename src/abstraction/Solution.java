package abstraction;
import java.util.*;
public class Solution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        bank b=new atm();
        while(true) {
            System.out.println("select the kind of service \n 1)Deposit \n 2)Withdraw \n 3) check balance");
            int choice=sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("enter the amount you want to deposit!");
                    int deposit = sc.nextInt();
                    b.deposit(deposit);
                    System.out.println("-------------------------------------");
                    break;
                case 2:
                    System.out.println("enter the amount you want to Withdraw!");
                    int withdraw = sc.nextInt();
                    b.withdraw(withdraw);
                    System.out.println("-------------------------------------");
                    break;
                case 4:
                    System.out.println("thank you!");
                    System.exit(0);
                    System.out.println("-------------------------------------");
                    break;
                case 3:
                    b.balance();
                    System.out.println("-------------------------------------");
                    break;
                default:
                    System.out.println("invalid choice");
                    break;
            }

        }
    }
}
