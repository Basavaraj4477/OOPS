package comparator;

import java.util.Comparator;
import java.util.TreeSet;

public class testingstudent {
    public static void main(String[] args){
        Student s1=new Student(11,"shashank");
        Student s2=new Student(14,"shashi");
        Student s3=new Student(15,"ravi");
       sortstudentbyage age=new sortstudentbyage();
        sortingbyname name=new sortingbyname();

        TreeSet<Student> s=new TreeSet<Student>(name);
        s.add(s1);
        s.add(s2);
        s.add(s3);
        for(Student l:s){
            System.out.println(l);
        }


    }
}
