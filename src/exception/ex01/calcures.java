package exception.ex01;

public class calcures implements exp {
    @Override
   public int add(int a,int b){
        int result=a+b;
        return result;
    }
    @Override
    public int mul(int a,int b){
        int result=a*b;
        return result;
    }
    @Override
    public int sub(int a,int b){
        int result=a-b;
        return result;
    } @Override
    public int div(int a,int b){
        int result=a/b;
        return result;
    }
public static void main(String[] args){
        calcures c=new calcures();
       int add= c.add(2,5);
       int  sub=c.sub(2,5);
       int  div=c.div(2,5);
        int mul=c.mul(2,5);
        System.out.println(add);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
}
}
