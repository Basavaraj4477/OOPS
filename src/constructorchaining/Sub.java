package constructorchaining;

public class Sub extends Super {
    Sub(){
        this(12);
        System.out.println("4");
    }
    Sub(int w){
        super(11);
        System.out.println("3");
    }
    public static void main(String[] args){

        Sub s1=new Sub();
    }
}
