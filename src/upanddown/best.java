package upanddown;
public class best {
    public static void main(String[] args) {
        vechile v = new car();
       v.functions();
       v.gears();
       car c=(car) v;
       System.out.println(c.price);
       System.out.println(c.name);
        c.cars();
    }
}