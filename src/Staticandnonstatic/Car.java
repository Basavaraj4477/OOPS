package Staticandnonstatic;

public class Car {
    static int l=12;
    static void drive(){
        System.out.println("you can drive the car:");
    }
    public static void main(String[] args){
        System.out.println(l);
        drive();

    }
}
