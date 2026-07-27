package hashset;

import javax.swing.text.html.parser.TagElement;

public class student implements Comparable<student>{
    int age;
    String name;
    student(int age,String name){
        this.age=age;
        this.name=name;
    }
    @Override
    public String toString(){
        return this.age+" "+this.name;
    }
    /*

    @Override
    public int compareTo(student s){
        return this.age-s.age;
    }
       */
    @Override
    public int compareTo(student s){
        return this.name.compareTo(s.name);
    }



}
