package twentyeight;

public class practice {
    int age;
    String name;
    float salary;
    practice(int age,String name,float salary){
        this.age=age;
        this.name=name;
        this.salary=salary;
    }

    public String toString() {
        return "tha name of the candidate is "+name+" and his age is"+this.age+" and his salary is "+this.salary;
    }
    public boolean isequal(Object obj){
        practice pp=(practice) obj;
        return this.age==pp.age && this.name== pp.name && this.salary==pp.salary;

    }

    public static void main(String []args){
        practice p1=new practice(80,"rajashekar",500000.00f);
        practice p2=new practice(80,"rajashekar",400000.9f);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p1.equals(p2));



    }
}
