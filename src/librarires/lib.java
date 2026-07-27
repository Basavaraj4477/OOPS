package librarires;
import java.util.*;
public class lib {
    int age;
    String name;
    lib(int age,String name){
        this.age=age;
        this.name=name;
    }
    @Override
    public String toString(){
        return "age"+age+" "+" name"+name;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        lib l1=new lib(101,"robert");
        lib l2=new lib(102,"jesus");
        lib l3=new lib(103,"jessica");
        lib[] l=new lib[3];
        l[0]=l1;
        l[1]=l2;
        l[2]=l3;
       for(int i=0;i<l.length;i++){
           System.out.println(l[i]);
       }

    }
}
