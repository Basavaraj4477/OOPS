import java.util.HashSet;
import java.util.LinkedHashSet;

public class set {
    /*set is a predefined interface called as set there are three implementation classes they are hash set and linked hashset */
    public static void main(String[] args){
        HashSet s=new HashSet();
        s.add(9);
        s.add(9);
        s.add("randwa");
        s.add(0.009);
        s.add('t');
        System.out.println(s);
        LinkedHashSet dd=new LinkedHashSet();
        dd.add("email");
        dd.add('l');
        dd.add(900000);
        dd.add(4433322.22);
        dd.add(true);
        System.out.println(dd);
    }
}
