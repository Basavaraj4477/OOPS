package practicinginterface;

public class ttt extends testing implements qspider,jspider {
    @Override
    public void develop() {
        System.out.println("jspiders develop the projects!");
    }

    @Override
    public void test() {
        System.out.println("jspiders develop the projects!");
    }
    @Override
    public void display() {
        System.out.println("just to develop!");
    }
    public static void main(String[] args){
ttt t1=new ttt();
t1.develop();
t1.test();
t1.display();
    }
}
