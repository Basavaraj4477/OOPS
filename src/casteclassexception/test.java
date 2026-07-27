package casteclassexception;

public class test {
    public static void main(String args[]){
        father f=new daughter();
        /*
        System.out.println(f instanceof son);
        son s=(son) f;
        System.out.println(s.age);
        father n=new daughter();
        daughter d=(daughter) n;
        System.out.println(d.age);
        System.out.println(d.name);
*/
        if(f instanceof son){
            System.out.println("downcasting to son");
            son s=(son) f;
            System.out.println(s.age+" "+s.name);
        }
        else
        {
            System.out.println("downcasting to son");
            daughter d=(daughter) f;
            System.out.println(d.age+" "+d.name);
        }
    }
}
