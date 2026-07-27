package methiodoverriding;

public class bike extends vechile{
    @Override
    void start(){
        System.out.println("bike is started!");
        super.start();
    }
    @Override
    void stop(){
        System.out.println("bike is stopped!");
        super.stop();
    }
    int bike_price;
    String bike_name;
    bike(int bike_price,String bike_name){
        this.bike_price=bike_price;
        this.bike_name=bike_name;
    }
    public static void main(String[] args){
        bike b=new bike(900000,"hero honda");
        System.out.println("bike name:"+b.bike_name+"bike price:"+b.bike_price);
        b.start();
        b.stop();


    }
}
