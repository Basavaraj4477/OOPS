package librarires.allinone;

public class basv {
    int roll;
    String name;
    basv(int roll,String name){
        this.roll=roll;
        this.name=name;
    }
    public String toString(){
        return "the name is:"+this.name+" "+"and roll no is:"+roll;
    }
    public int hashcode(){
        return this.roll;
    }
    public boolean equals(Object obj){
        basv bb=(basv) obj;
        return this.roll==bb.roll && this.name==bb.name;
    }
    public static void main(String[] args){
        basv b1=new basv(10,"basavaraj");
        basv b2=new basv(10,"basavaraj");
        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b1.hashcode());
        System.out.println(b2.hashcode());
        System.out.println(b1.equals(b2));

    }
}
