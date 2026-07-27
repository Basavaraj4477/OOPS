package upanddown;

public class b2 extends b1{
    float salary=70007.00f;
    void show(){
        System.out.println("this is my cabin where i work!");
    }
    public static void main(String[] args){
        b1 b=new b2();
        System.out.println(b.age);
        b.display();
        b2 bb=(b2) b;
        System.out.println(bb.salary);
        bb.show();



    }
}
