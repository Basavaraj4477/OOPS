package method_overriding1;

public class watsapp_version_3 extends watsapp_version_2{
    @Override
    void display(){
        super.display();
        System.out.println("if the message was read blue mark is displayed!");
    }

    @Override
    void call() {
        super.call();
        System.out.println("Vedio call was supported");
    }
    void status(){
        System.out.println("status allows user to show there image and videos to the conected people!");
    }
}
