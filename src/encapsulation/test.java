package encapsulation;

public class test {
    public static void main(String[] args){
        encapsulation e=new encapsulation();
        e.setAge(40);
        int age=e.getAge();
        System.out.println("the age is:"+age);
        e.setName("srinivas");
        String name=e.getName();
        System.out.println("and the name is:"+name);
        e.setSalary(89000);
        int salary=e.getSalary();
        System.out.println(salary);

    }
}
