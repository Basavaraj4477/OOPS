package exception.ex01;

public class ex02{
    /* errors are the interiupt or a problem occurs during the program execution the errors are not handeled but the exception are handeled they are nothing but the interupts and blockage which can be handeled but in the
    exceptions there are two types they are checked exceptoion and uncheked exception checked exception are solved immidetely but the unchecked exception takes time but the checked exception are extends the exceptions where as the unchecked exceptions are not extend sthe runtime exception
     */
    public static void main(String[] args){
        try{
            System.out.println(10/0);

        }
       catch(Exception e){
           String s= e.getMessage();
           System.out.println(s);
       }
    }
}
