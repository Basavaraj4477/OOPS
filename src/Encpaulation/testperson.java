package Encpaulation;

public class testperson {
    public static void main(String[] args){
        person p=new person();
        p.SetAge(23);
        int age=p.GetAge();
        System.out.println(age);
        System.out.println(p.GetAge());

    }
}
