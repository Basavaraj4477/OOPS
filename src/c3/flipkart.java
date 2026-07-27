package c3;

public class flipkart {
    electronics wanttobuy(int choice){
        if(choice==1){
            System.out.println("object of the laptop is created!");
            laptop l=new laptop();
            return l;
        }
        else if(choice==1){
            System.out.println("object of the phoen is created!");
            phone p=new phone();
            return p;
        }
        else{
            return null;
        }
    }
}
