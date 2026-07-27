package Staticandnonstatic;

public class Test {
    public static void main(String[] args){
        System.out.println(Car.l);
        Car.drive();
        Car.l=2;
        System.out.println(Car.l);
    }
}
