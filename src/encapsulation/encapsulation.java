package encapsulation;

import java.awt.*;

public class encapsulation {
    /* this is encapsulaton this is the process of binding the variables and methods in the single entity called as the class.
    to achive the encapsulation we need to have a public non_abstract class and a private variable and the setter and the getter method.
     */
    private int age;
    private String name;
    void setAge(int age){
        this.age=age;
    }
    int getAge(){
        return age;
    }
    void setName(String name){
        this.name=name;
    }
    String getName(){
        return name;
    }
    private int salary;
    void setSalary(int salary){
        if(salary>0){
            this.salary=salary;
        }
        else{
            System.out.println("salary not found");
        }
    }
    int getSalary(){
        return salary;
    }
}
