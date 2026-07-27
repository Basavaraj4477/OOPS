package abstraction;

public class atm implements bank{
    int balance=10000;
    @Override
   public void deposit(int amount){
        balance=balance+amount;
        System.out.println("the available balance is :"+balance);
    }
    @Override
    public void withdraw(int amount){
        balance=balance-amount;
        System.out.println("the available balance is:"+balance);    }
    @Override
    public void balance(){
        System.out.println("the available balance is:"+balance);
    }

}
