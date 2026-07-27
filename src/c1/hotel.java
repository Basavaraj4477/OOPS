package c1;

public class hotel {
    food order(int choice){
        if(choice==1){
            System.out.println("idly object is created");
            idly i=new idly();
            return i;
        }
        else if(choice==2){
            System.out.println("dosa object is created");
            dosa d=new dosa();
            return d;
        }
        else{
            System.out.println("dosa object is created");
            vada v=new vada();
            return v;
        }
    }
}
