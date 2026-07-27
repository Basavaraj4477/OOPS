package typecasting;

public class basics {
    public static void main(String[] args){
        int a=90;
        char c=(char) a;
        System.out.print(c);
        double d=9.99;
        int s=(int) d;
        System.out.println(s);
        System.out.println('A'+'S');//integer value
        System.out.println("a"+22);//a22
        System.out.println('s'+23);//soe integer
        System.out.println('s'+"d");//sd
        System.out.println(97+"dd");//97dd
        float f=9.8f;
        long t=999999999999999999l;
        System.out.println(t);
        int i=130;
        byte b=(byte) i;
        System.out.println(b);
        int r=10;
        float g=r;
        System.out.println(g);
    }
}
