package custom_exception;

public class invalidage extends RuntimeException{
    private String message;
    invalidage(String message){
        this.message=message;
    }
    public String getMessge(){
       return message;
    }
}
