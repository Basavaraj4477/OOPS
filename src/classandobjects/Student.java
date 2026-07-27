package classandobjects;

public class Student {
    String name;
    int rollno;
    public static void main(String[] args){
        Student s1=new Student();
        Student s2=new Student();
        s1.name="veeresh";
        s1.rollno=500;
        s2.name="veeresh Dore";
        s2.rollno=504;
        System.out.println("the student1 details are:"+s1.name +"and his roll no is"+s1.rollno);
        System.out.println("the student1 details are:"+s2.name +"and his roll no is"+s2.rollno);
    }
}
