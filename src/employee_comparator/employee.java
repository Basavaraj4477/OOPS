package employee_comparator;

public class employee {
    int eid;
    String ename;
    float salary;
    public employee(int eid,String ename,float salary){
        this.eid=eid;
        this.ename=ename;
        this.salary=salary;
    }
    @Override
    public String toString(){
        return this.eid+" "+this.ename+" "+this.salary;
    }

}
