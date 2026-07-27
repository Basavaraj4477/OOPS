package encapsulation;

public class cpt2 {
    private int id;
    private String name;
    float salary;
    void setidname(int id,String name){
        this.id=id;
        this.name=name;
    }
    void setSalary(float salary){
        this.salary=salary;
    }
    float getSalary(){
        return salary;
    }
        public static void main(String[] args){
        cpt2 c2=new cpt2();
        c2.setidname(1,"basavaraj");
        c2.setSalary(890000.0f);
        float salary=c2.getSalary();
            System.out.println(c2.id);
            System.out.println(c2.name);
        System.out.print(salary);
        }
}
