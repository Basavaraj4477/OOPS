package librarires;

public class employee {
    int eid;
    String ename;
    employee(int eid,String ename){
        this.eid=eid;
        this.ename=ename;
    }
    public boolean equals(Object obj){
        employee em=(employee) obj;
        return this.eid==em.eid && this.ename==em.ename;
    }
    public int hashcode(){
        return eid;
    }
    public static void main(String[] args){
        employee e1=new employee(22,"raju");
        employee e2=new employee(22,"raju");
        System.out.println(e1.equals(e2));
        System.out.println(e1.hashcode());
        System.out.println(e2.hashcode());


    }
}
