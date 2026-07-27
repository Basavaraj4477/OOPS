package librarires;

public class student {
    int age;
    String name;
    student(int age,String name){
        this.age=age;
        this.name=name;
    }
    public String toString(){
        return "The name is "+this.name+" "+"and age is "+this.age;
    }
    public int hashcode() {
        return this.age;
    }
    public boolean equals(Object obj){
        student s=(student) obj;
        return this.age==s.age && this.name==s.name;
    }
    public static void main(String[] args){
        student s1=new student(21,"ram");
        student s2=new student(21,"ram");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s1.hashcode());
        System.out.println(s2.hashcode());
        System.out.println(s1.equals(s2));
    }


}
