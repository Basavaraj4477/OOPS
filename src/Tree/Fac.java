package Tree;

import com.sun.source.tree.Tree;

import java.util.TreeSet;

public class Fac implements Comparable<Fac>{
    String fname;
   int  fid;
    float salary;
    Fac(int fid,String fname,float salary){
        this.fid=fid;
        this.fname=fname;
        this.salary=salary;
    }
    @Override
    public String toString(){
        return "faculty details "+this.fid+" "+this.fname+" "+this.salary;
    }
    /*
    @Override
    public int compareTo(Fac fac){
        return this.fid-fac.fid;
    }

    @Override
    public int compareTo(Fac fac){
        return this.fname.compareTo(fac.fname);
    }
    */
    @Override
    public int compareTo(Fac fac){
        return(int) (this.salary-fac.salary);
    }

    public static void main(String[] args){
        Fac f1=new Fac(1,"raju",70000.0f);
        Fac f2=new Fac(7,"manju",700000.0f);
        Fac f3=new Fac(9,"ranju",90000.0f);
        Fac f4=new Fac(12,"sanju",170000.0f);
        TreeSet<Fac> fac=new TreeSet<>();
        fac.add(f1);
        fac.add(f2);
        fac.add(f3);
        fac.add(f4);
        for(Fac u:fac){
            System.out.println(u);
        }
    }
}
