package hashset;

import com.sun.source.tree.Tree;

import java.util.TreeSet;

public class hellobhai {
    public static void main(String[] args){
        student s1=new student(12,"daksh");
        student s2=new student(13,"dakshini");
        student s3=new student(14,"raju");
        student s4=new student(15,"rukku");
        TreeSet<student> t1=new TreeSet<>();
        t1.add(s1);
        t1.add(s2);
        t1.add(s3);
        t1.add(s4);
        for(student s:t1){
            System.out.println(s);
        }
    }
}
