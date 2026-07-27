package encapsulation;
import java.util.*;
public class chatgptq1 {
    private int password;
    void setPassword(int password){
        this.password=password;
    }
    int getPassword(){
        return password;
    }
    void validate_password(int key){
        if(key==password){
        System.out.println("key is valid!");
        }
        else{
            System.out.println("key is Invalid!");
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        chatgptq1 g1=new chatgptq1();
        g1.setPassword(12300);
        int password=g1.getPassword();
        System.out.println("enter your password!");
        int key=sc.nextInt();
        g1.validate_password(key);


    }
}
