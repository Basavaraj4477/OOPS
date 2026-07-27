package bank;

public class customer implements hdfc {
    @Override
    public void deposit(){
        System.out.println("despositedsuccessfully");
    }
    @Override
    public void withdraw(){
        System.out.println("withdrawn ssuccessfully");
    }
    public static void main(String[] args){
customer c=new customer();
c.deposit();
c.withdraw();

    }
}

