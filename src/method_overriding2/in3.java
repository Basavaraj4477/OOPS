package method_overriding2;

public class in3 extends  in2{
    @Override
    void upload(){
        super.upload();
        System.out.println("user can upload videos!");
    }
    @Override
    void dm(){
        super.dm();
        System.out.println("user can direct message images!");
    }
    void story(){
        System.out.println("user can upload their story!");
    }
}
