package filehandeling_serialization_and_all;

import comparator.Student;

import java.io.Serializable;

public class student implements Serializable {
    int age;
    String name;
    float fees;
    student(int age,String name,float fees){
        this.age=age;
        this.name=name;
        this.fees=fees;
    }
    public String toString(){
        return this.name+" "+this.age+" "+this.fees;
    }
}
