public class libraries {
int age;
libraries(int age){
    this.age-=age;
}
public boolean equals(Object obj){
    libraries l=(libraries) obj;
    return this.age==l.age;
}
public static void main(String[] args){
    libraries l1=new libraries(22);
    libraries l2=new libraries(22);
    System.out.println(l1.equals(l2));
}
}
