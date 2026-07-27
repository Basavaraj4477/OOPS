package librarires.allinone;

public class singleton {
    String name="basavaraj";
    int age=20;
    static singleton s1=null;
    private singleton(){
        System.out.println("jesus is great!");
    }
    public static singleton oncreatemethod(){
        if(s1==null){
            s1=new singleton();
        }
        else{
            System.out.println("no object creation is needed!");
        }
        return s1;
    }
}
