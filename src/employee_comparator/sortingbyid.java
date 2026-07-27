package employee_comparator;

import java.util.Comparator;

public class sortingbyid implements Comparator<employee> {
    public int compare(employee x,employee y){
        return x.eid-y.eid;
    }
}
