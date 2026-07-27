package c2;

public class cafe {
    bawerages wanttodrink(int choice){
        if(choice==1){
            tea t=new tea();
            return t;
        }
        else if(choice==2){
            coffee c=new coffee();
            return c;
        }
        else{
            return null;
        }
    }
}
