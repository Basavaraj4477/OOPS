package c2;
import java.util.*;
public class test {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        cafe c=new cafe();
        System.out.println("what you want to drink \n 1:tea\n 2:coffee");
        int choice=sc.nextInt();
        bawerages obj=c.wanttodrink(choice);
        if(obj instanceof tea){
            System.out.println("tea is ordered");
        }
        else if(obj instanceof coffee){
            System.out.println("coffee is ordered");
        }
        else{
            System.out.println("please select the correct option!");
        }
    }
}
