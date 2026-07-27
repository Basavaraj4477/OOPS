package practice;

public class Employee extends vechile{
    int id;
    String name;
    float salary;
    static String company_name;
    static{
         String company_name="Infosysis";
        System.out.println("this is static block which is executed before the main method and even during before the classloading!");
    }
    {
        System.out.println("this is nonstatic block executed after the method is called! rathe then this there is no function or task is performed by this block!");
    }
    Employee(){
        super("hayabuza",40000);
        System.out.println("this is default constructor !");
    }
    Employee(int id,String name,float salary){
        this();
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
void displayDetails(){
        System.out.println("employee id "+id+" name "+name+" salary "+salary);
}
static void showCompany(){
        System.out.println(company_name);
}
void calculatesalary(){
        System.out.println("calculating the slary:");
}
float calculatesalary(float monthlysalary){
        float annualsalary=monthlysalary*12;
        return annualsalary;
}
float calculatesalary(float bonus,float monthlysalary){
    float annualsalary=monthlysalary*12;
    float result=annualsalary+bonus;
    return result;
}
void testscope(){
        float salary=50000;
        System.out.println(salary);
    System.out.println(this.salary);
}
public static void main(String[] agg){
    Employee E=new Employee(8,"Basavaraj",450000);
    E.displayDetails();
    E.calculatesalary();;
    float calculated=E.calculatesalary(400000.0f);
    float calculated1=E.calculatesalary(20000.00f,40000.0f);
System.out.println(calculated);
    System.out.println(calculated1);
    }
}
