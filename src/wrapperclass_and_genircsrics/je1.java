package wrapperclass_and_genircsrics;
import java.util.ArrayList;
import java.util.LinkedList;

public class je1 {
    public static void main(String[] args){
        ArrayList<Integer> d=new ArrayList<Integer>();
        d.add(9);
        d.add(78);
        d.add(67);
        d.add(65);
        d.add(63);
        System.out.println("the elements present in array list are:"+d);
        LinkedList<Integer> l=new LinkedList<Integer>();
        l.addAll(d);
        System.out.println("the elements present in array list are:"+l);
        l.add(44);
        l.add(65);
        System.out.println( l.containsAll(d)+" "+ d.containsAll(l));
        System.out.println("the elements present in array list are:"+l);
        l.removeAll(d);
        System.out.println("the elements present in linked list are:"+l);
        LinkedList<String> s1=new LinkedList<String>();
        s1.add("sanju");
        s1.add("geetha");
        s1.add("reeta");
        s1.add("shwetha");
        s1.add("jyothi");
        System.out.println(s1);
        System.out.println(s1.size());
        for(String s:s1){
            System.out.println(s);
        }
        for(int i:l){
            System.out.println(i);
        }
        for(int i:d){
            System.out.println(i);
        }

        for(int i:d){
            System.out.println(i);
        }
    }
}
