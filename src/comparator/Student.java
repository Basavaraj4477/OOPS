package comparator;

import java.util.Comparator;

public class Student {
    int age;
    String name;
    public int compare(Student x,Student y){
        return x.age-y.age;
    }
    public Student(int age,String name){
        this.age=age;
        this.name=name;
    }
    public String toString(){
        return this.age+" "+this.name;
    }

}
