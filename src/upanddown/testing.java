package upanddown;

public class testing {
    public static void main(String[] args){
        father f=new son();
        son s=(son) f;
        System.out.println(f.age);
        System.out.println(f.name);
        System.out.println(s.age);
        System.out.println(s.name);
    }
}
