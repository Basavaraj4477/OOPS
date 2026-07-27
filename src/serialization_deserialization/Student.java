package serialization_deserialization;

import java.io.Serializable;

public class Student implements Serializable {
    int age;
    String name;
    float fees;
    public Student(int age,String name,float fees){
        this.name=name;
        this.age=age;
        this.fees=fees;
    }
    @Override
    public String toString(){
        return this.age+" "+this.name+" "+this.fees;
    }
}
