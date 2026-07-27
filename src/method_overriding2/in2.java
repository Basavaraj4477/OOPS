package method_overriding2;

public class in2 extends instagram{
    @Override
    void upload(){
        super.upload();
        System.out.println("users can upload the gifs!");
    }
    void dm(){
        System.out.println("user can send direct message to the other user!");
    }
}
