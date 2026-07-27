package hashset;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.TreeSet;

public class demo1 {
    public static void main(String[] args){
        HashSet s=new HashSet();
        s.add(90);
        s.add("ranga");
        s.add(90.00f);
        s.add('m');
        System.out.println(s);
        LinkedHashSet ls=new LinkedHashSet();
        ls.add(90);
        ls.add("ranga");
        ls.add(90.00f);
        ls.add('m');
        System.out.println(ls);
        TreeSet<Integer> ts=new TreeSet();
        ts.add(23);
        ts.add(22);
        ts.add(24);
        ts.add(26);
        ts.add(9);
        System.out.println(ts);
        for(int i:ts){
            System.out.println(i);
        }
        TreeSet<String> s1=new TreeSet<>();
        s1.add("a");
        s1.add("b");
        s1.add("d");
        s1.add("c");
        for(String i:s1){
            System.out.println(i);
        }
        System.out.println("a".compareTo("b"));
    }
}
