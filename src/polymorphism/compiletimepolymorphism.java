package polymorphism;

public class compiletimepolymorphism {
    void purchasae(int price){
        System.out.println("the product price is:"+price);
    }
    void purchasae(String name,int price){
        System.out.println("the product price is:"+price+"and product name is:"+name);
    }
    void purchasae(String company){
        System.out.println("the product company is:"+company);
    }
}
