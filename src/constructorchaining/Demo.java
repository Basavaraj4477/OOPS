package constructorchaining;

public class Demo {
    Demo(int n){
        this(5.5);
        System.out.println("4");
    }
    Demo(double n){
        this("heelo");
        System.out.println("3");
    }
    Demo(String n){
        this(12,"reddy");
        System.out.println("2");
    }
    Demo(int n,String c){
        System.out.println("1");
    }

    Demo(){
        this(10);
        System.out.println("5");
    }
    public static void main(String[] args){
        System.out.println("start");
        Demo d1=new Demo();
        System.out.println("end");
    }
}
