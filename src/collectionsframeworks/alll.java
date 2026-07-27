package collectionsframeworks;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
public class alll {
    public static void main(String[] args){
        ArrayList a=new ArrayList();
        a.add(21);
        a.add(1);
        a.add(24);
        a.add(25);
        System.out.println(a);
        LinkedList l=new LinkedList();
        l.addAll(a);
        l.add(33);
        l.add(33);
        System.out.println(l);
        System.out.println(a.containsAll(l));
        System.out.println(l.containsAll(a));
        System.out.println(l.removeAll(a));
        System.out.println(l);
        l.add(2,23);
        System.out.println(l);
        l.set(2,4);
        System.out.println(l);
        System.out.println("before sorting!");
        for(int i=0;i<l.size();i++){
            System.out.println(l.get(i));
        }
        Collections.sort(l);
        System.out.println("after sorting!");
        for(int i=0;i<l.size();i++){
            System.out.println(l.get(i));
        }

    }
}
