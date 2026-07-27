package abstraction;

public class accountholder {
    public static void main(String[] args){
        bank b=new atm();
        b.balance();
        b.deposit(1000);
        b.balance();
        b.withdraw(2000);
        b.balance();

    }
}
