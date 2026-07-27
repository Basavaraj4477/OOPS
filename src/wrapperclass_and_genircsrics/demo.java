package wrapperclass_and_genircsrics;
import java.util.ArrayList;
import java.util.Collections;

public class demo {
    public static void main(String[] args){
        /*in this we are going to see about the wrapper classes the classes which are derived from the primitive data types are called as the wrapper class and we are also going to see the genirics theat are the element specific*/
        int a=9;
        Integer obj=new Integer(10);
        System.out.println(a+" "+obj);
        char c='e';
        Character c1=new Character(c);
        System.out.println(c+" "+c1);
        ArrayList<Integer> u=new ArrayList<Integer>();
        u.add(45);
        u.add(454);
        u.add(41);
        u.add(456);
        Collections.sort(u);
        for(int i:u){
            System.out.println(i);
        }
    }
}
