package c1;
import java.util.*;
public class test {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        hotel h1=new hotel();
        System.out.println("enter your choice!");
        int enter=sc.nextInt();
        food obj=h1.order(enter);
        if(obj instanceof idly){
            System.out.println("idly is orderd!");
        }
        else if(obj instanceof dosa){
            System.out.println("dosa is orderd!");
        }
        else{
            System.out.println("vada is orderd!");
        }
    }
}
