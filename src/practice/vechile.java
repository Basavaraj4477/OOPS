package practice;

public class vechile {
    vechile(String name,int price){
        this(2025,"unicorn");
        System.out.println("name "+name+" price "+price);
    }
    vechile(int modelyear,String brand){
        this("unicorn",150000,2026);
        System.out.println("model year"+ modelyear+" vechile brand"+brand);
    }
    vechile(String vechile_name,int price,int model_year){
        System.out.println("vechile name "+vechile_name+" vechile price"+price+" model_year "+model_year);
    }
    vechile(float price,String name){
        System.out.println("price "+price+" name "+name);
    }
    public static void main(String[] args){
        vechile v1=new vechile(9000000.00f,"BMW");
        vechile v2=new vechile("porshe",400000000,2030);
        vechile v3=new vechile(2032,"BMW version 2033");
        vechile v4=new vechile("jaguar",3444444);
    }
}

