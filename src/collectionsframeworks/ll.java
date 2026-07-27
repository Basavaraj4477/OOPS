package collectionsframeworks;
import java.util.LinkedList;
public class ll {
    public static void main(String[] args){
        LinkedList l=new LinkedList();
        l.add(32);
        l.add(33);
        l.add(34);
        l.add(35);
        System.out.println(l);
        for(int i=0;i<l.size();i++){
            System.out.println(l.get(i));
        }
        for(int i=l.size()-1;i>=0;i--){
            System.out.println(l.get(i));
        }
int x[]={33,4,3,2,1,22};
        System.out.println(x.length);
        String name="basavaraj";
        System.out.println(name.length());
        System.out.println(l.size());
    }
}
