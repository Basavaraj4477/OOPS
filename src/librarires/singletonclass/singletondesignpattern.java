package librarires.singletonclass;
/*in interview you will asked a question such that did you know about any patter method then you need  to answer that yes single ton class where we need to create a single object for a class such that it can be created by using the private constructer  and public static helper method and static nonpremitive object declaration.
*/
public class singletondesignpattern {
    static singletondesignpattern s1=null;
    private singletondesignpattern(){
        System.out.println("this is single ton class where there is only one object is required:");
    }
    public static void objectcreation(){
        if(s1==null){
            s1=new singletondesignpattern();
        }
        else{
            System.out.println("no object creation is required:");
        }
    }
}
