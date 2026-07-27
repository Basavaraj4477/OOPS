package arrays;
import java.util.*;
public class demoq {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[] = {12, 12, 33, 44, 55, 33, 55};
        System.out.println("Enter the value of the key!");
        int key=sc.nextInt();
        System.out.println(arr.length);
        int count = 0;
        for (int i=0; i<arr.length-1; i++) {
            if(arr[i]==key){
                count++;
            }
        }
        System.out.println("the number of duplicates  of " +key+ " is :"+count);

    }
}