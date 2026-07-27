package constructer_overloading;

public class son extends father{
    int age=20;
    String name="Basavaraj";
    void function(){
        int age=21;
        System.out.println(age);
        System.out.println(this.age);
        System.out.println(super.age);

    }
}
