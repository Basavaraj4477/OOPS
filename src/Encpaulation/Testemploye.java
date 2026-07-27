package Encpaulation;

import java.util.Scanner;

public class Testemploye {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        employee e=new employee();
        e.setId(34);
        int idno=e.getid();
        System.out.println("the idnumber is "+idno);
        System.out.println("enter the name1");
        String s=sc.next();
        e.setName(s);
        String nam=e.getName();
        System.out.println("the name is "+nam);
    }
}
