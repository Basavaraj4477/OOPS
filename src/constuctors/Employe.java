package constuctors;

public class Employe {
    int id;
    String name;
    double salary;
    Employe(int id, String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    void display(){
        System.out.println("Employee id"+this.id);
        System.out.println("Employee name"+this.name);
        System.out.println("Employee salary"+this.salary);
    }
    public static void main(String[] args){
        Employe e1=new Employe(12,"bailu",120000);
        Employe e2=new Employe(13,"sakti",300000);
        /*
        System.out.println("==================");
        System.out.println("Employee id:"+e1.id);
        System.out.println("Employee name:"+e1.name);
        System.out.println("Employee name:"+e1.salary);
        System.out.println("==================");
        System.out.println("Employee id:"+e2.id);
        System.out.println("Employee name:"+e2.name);
        System.out.println("Employee name:"+e2.salary);

         */
        e1.display();
        e2.display();
    }
}
