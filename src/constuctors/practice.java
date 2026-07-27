package constuctors;

public class practice {
    int eid;
    int esalary;
    String ename;
     practice(int eid,int esalary,String ename){
     this.eid=eid;
     this.esalary=esalary;
     this.ename=ename;
    }
    void display(){
        System.out.println("employee id "+this.eid+" emplyee salary "+this.esalary+" employee name "+this.ename);
    }
    public static void main(String[] args){
         practice p1=new practice(1,20000,"Zuber");
        practice p2=new practice(2,30000,"Abdul");
        practice p3=new practice(3,40000,"shaik");
        p1.display();
        p2.display();
        p3.display();
    }
}
