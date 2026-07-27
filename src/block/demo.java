package block;

public class demo {
   static  int age;
    static{
        System.out.println("Initilizing");
        age=20;
    }
    static{
        System.out.println("static 2");
        age=90;
    }
    public static void main(String[] args){
        System.out.println("age "+ demo.age);
    }
    static{
        System.out.println("static 3");
        age=21;
    }

}
