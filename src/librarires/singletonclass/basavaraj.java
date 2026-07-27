package librarires.singletonclass;

public class basavaraj {
    int age=20;
    String name="basavaraj";
    static basavaraj b1=null;
    private basavaraj(){
        System.out.println("this is the private constructer which is accessed in the same class!");
    }
    public static basavaraj helpermethod(){
        if(b1==null){
            b1=new basavaraj();
        }
        else{
            System.out.println("no object creation is required!");
        }
        return b1;
    }
}
