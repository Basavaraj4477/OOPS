package employee_comparator;
import practice.Employee;

import java.util.TreeSet;
public class testing_employee {
    public static void main(String[] args){
        employee e1=new employee(101,"basava",708980.0f);
        employee e2=new employee(107,"sharanu",70899990.0f);
        employee e3=new employee(106,"shiva",708922280.0f);
        sortingbyid eid=new sortingbyid();
        sortingbyename ename=new sortingbyename();
        sortingbysalary salary=new sortingbysalary();
        TreeSet<employee> ts=new TreeSet<employee>(salary);
        ts.add(e1);
        ts.add(e2);
        ts.add(e3);
        for(employee e:ts){
            System.out.println(e);
        }
    }
}
