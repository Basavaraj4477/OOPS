package librarires.aadarcard;

public class aadarcard {
    String name="mallya";
    static aadarcard a1=null;
    private aadarcard(){
        System.out.println("this is aadar card which is unique for all!");
    }
    public static aadarcard aadarobjcreation(){
        if(a1==null){
            a1=new aadarcard();
        }
        else{
            System.out.println("not created!");
        }
        return a1;
    }
}
