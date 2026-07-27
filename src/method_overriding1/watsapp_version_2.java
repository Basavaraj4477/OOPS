package method_overriding1;

public class watsapp_version_2 extends watsapp_version_1{
    @Override
    void display(){
        super.display();
        System.out.println("double tick");
    }
    void call(){
        System.out.println("normal call was supported!");
    }
}
