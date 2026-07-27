package rt1;

public class mainclass {
    void develop(employee obj){
        obj.work();
    }
    public static void main(String args[]){
        mainclass mc =new mainclass();
        mc.develop(new developer());
        mc.develop(new tester());

    }
}
