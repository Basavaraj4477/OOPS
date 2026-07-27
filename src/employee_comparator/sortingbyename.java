package employee_comparator;

import java.util.Comparator;

public class sortingbyename implements Comparator<employee> {
    public int compare(employee x,employee y){
        return x.ename.compareTo(y.ename);
    }
}
