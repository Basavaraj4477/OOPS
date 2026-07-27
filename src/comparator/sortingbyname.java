package comparator;

import java.util.Comparator;

public class sortingbyname implements Comparator<Student> {
    public int compare(Student x,Student y){
        return x.name.compareTo(y.name);
    }
}
