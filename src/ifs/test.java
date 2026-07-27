package ifs;

public class test implements ifs{
    @Override
    public void display(){
        System.out.println("the balance is 50000");
    }
    public static void main(String[] args){
        test t=new test();
        System.out.println(ifs.balance);
        t.display();

    }
}
