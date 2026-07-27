package methiodoverriding;

public class car extends vechile{
    @Override
    void start(){
        System.out.println("Car has been started");
        super.start();
    }
    @Override
    void stop(){
        System.out.println("Car has been stopped");
        super.stop();
    }
    int car_price;
    String car_company;
    car(int car_price,String car_company){
        this.car_price=car_price;
        this.car_company=car_company;
    }
    public static void main(String[] args){
        car c=new car(400000,"fortuner");
        System.out.println(c.car_company+" "+c.car_price);
        c.start();
        c.stop();
    }
}
