package constuctors;

public class constructoroverriding {
    int n;
    String name;
    constructoroverriding(int n){
        this.n=n;
        System.out.println(this.n);
    }
    constructoroverriding(String name){
        this.name=name;
        System.out.println(this.name);
    }
    constructoroverriding(int n,String name){
        this.n=n;
        this.name=name;
        System.out.println(this.n+" "+this.name);
    }
    constructoroverriding(String name,int n){
        this.name=name;
        this.n=n;
        System.out.println(this.name+" "+this.n);
    }

    public static void main(String[] args){
        constructoroverriding c1=new constructoroverriding(100);
        constructoroverriding c2=new constructoroverriding(100,"shakti");
    }
}
