package hashset;

import java.util.TreeSet;

public class don {
    public static void main(String[] args){
        treeset t1=new treeset(10);
        treeset t2=new treeset(30);
        treeset t3=new treeset(50);
        treeset t4=new treeset(40);
        TreeSet<treeset> ts=new TreeSet<>();
        ts.add(t1);
        ts.add(t2);
        ts.add(t3);
        ts.add(t4);
       for(treeset i:ts){
           System.out.println(i);
       }
      }
}
