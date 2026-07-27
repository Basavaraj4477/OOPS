package librarires.singletonclass;

public class primeminister {
    String name="modi";
    int age=67;
    static primeminister p1=null;
    private primeminister(){
        System.out.println("prime minister name is narendramodi!");
    }
    public static primeminister creatingobject(){
        if(p1==null){
            p1=new primeminister();
        }
        else{
            System.out.println("no object creation needed!");
        }
        return p1;
    }
}
