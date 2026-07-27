package employee_comparator;

import java.util.Comparator;

public class sortingbysalary implements Comparator<employee>{
    public int compare(employee x,employee y){
        return (int)(x.salary-y.salary);
    }
}
