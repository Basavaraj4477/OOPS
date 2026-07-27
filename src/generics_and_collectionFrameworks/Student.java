package generics_and_collectionFrameworks;
import java.util.ArrayList;
public class Student {
    int age;
    String name;
    Student(int age,String name){
        this.age=age;
        this.name=name;

    }
    public static void main(String[] args){
     Student s1=new Student(21,"basavaraj");
     Student s2=new Student(22,"shivappa");
     Student s3=new Student(23,"basappa");
     ArrayList<Student> a=new ArrayList<Student>();
     a.add(s1);
     a.add(s2);
     a.add(s3);
    for(Student i:a){
        System.out.println(i.age+" "+i.name);
    }

    }
}
