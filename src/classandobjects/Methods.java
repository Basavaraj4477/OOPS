package classandobjects;

public class Methods {

    void Add(int a,int b){
       int c=a+b;
       System.out.println(c);
   }
   void Sub(int a,int b){
        int c=a-b;
        System.out.println(c);
   }
   int Mul(int a,int b){
        int c=a*b;
        return c;
   }
   int Mul(int a,int b,int c){
        int d=a*b*c;
        return d;
   }
   public static void main(String[] args){
        Methods m1=new Methods();
        m1.Add(12,13);
        m1.Add(1,44);
        m1.Sub(22,1);
       int c= m1.Mul(1,3);
       System.out.println(c);
       System.out.println(m1.Mul(1,5,6));
       
   }
}
