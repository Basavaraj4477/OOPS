package classandobjects;

public class employee {
    String name="Sanket";
    float salary=900000.00f;
    public void Salary(){
      float total_salary=salary*12;
      System.out.println(total_salary);
    }
    public void salary(String name){
        float monthly_salary=80000.00f;
        float total_salary=monthly_salary*12;
        System.out.println(total_salary);
    }
    public float salary(String name,int age){
        float monthly_salary=88000.00f;
        float total_salary=monthly_salary*12;
        return total_salary;
    }
    public static void main(String[] args){
    employee e=new employee();
    e.Salary();
    e.salary("basavaraj");
    float salary=e.salary("siddalingappa bale",66);
    System.out.println(salary);
    }
}
