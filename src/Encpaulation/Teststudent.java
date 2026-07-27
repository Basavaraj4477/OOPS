package Encpaulation;

public class Teststudent {
    public static void main(String[] args){
        Student s=new Student();
        s.setString("Sunil");
        String S=s.getString();
        System.out.println(S);
        System.out.println(s.getString());
    }

}
