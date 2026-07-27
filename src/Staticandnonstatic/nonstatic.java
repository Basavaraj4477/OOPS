package Staticandnonstatic;

public class nonstatic {
    int age;
    String place;
    String name;
    Float amount;
    int  person(){
        System.out.println("hello student");
        int student_fees=60000;
        int scholarship_amount=20000;
        int total_fees=student_fees-scholarship_amount;
        return total_fees;
    }
    public static void main(String[] args){
    nonstatic ns=new nonstatic();
    ns.age=20;
    ns.place="shorapur";
    ns.name="noman";
    ns.amount=900000.0f;
    System.out.println("age "+ns.age+" place "+ns.place+" name "+ ns.name+" amount "+ns.amount);
    System.out.println(ns.person());

    }

}
