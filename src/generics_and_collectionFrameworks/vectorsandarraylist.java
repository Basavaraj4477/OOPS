package generics_and_collectionFrameworks;

import java.util.ArrayList;
import java.util.Vector;

public class vectorsandarraylist {
    String name;
    int age;
    vectorsandarraylist(int age,String name){
        this.age=age;
        this.name=name;
    }
    public static void main(String[] args){
        ArrayList al=new ArrayList();
        al.add(12);
        al.add(23.22);
        al.add("vasu");
        al.add('R');
        System.out.println(al);
        ArrayList<String> s=new ArrayList<String>();
        s.add("mangya");
        s.add("msngya");
        s.add("20");
        s.add("ranga");
        System.out.println(s);
        Vector v=new Vector();
        v.add("lucky");
        v.add("lowde");
        v.add("randke");
        System.out.println(v);
        Vector<String> vv=new Vector<String>(v);
        vv.add("90");
        System.out.println(vv);
        vectorsandarraylist v1=new vectorsandarraylist(21,"shivya");
        vectorsandarraylist v2=new vectorsandarraylist(22,"adya");
        vectorsandarraylist v3=new vectorsandarraylist(23,"mithun");
        Vector<vectorsandarraylist> b=new Vector<vectorsandarraylist>();
        b.add(v1);
        b.add(v2);
        b.add(v3);
        for(vectorsandarraylist vvv:b){
            System.out.println("the age is:"+vvv.age+" "+"and the name is:"+vvv.name);
        }


    }
}
