package constructorchaining;

public class Super {
    Super(int n)
    { this("hello");

        System.out.println("2");
    }
    Super(String h){
        System.out.println("1");
    }
}
