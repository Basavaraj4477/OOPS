import java.util.HashMap;
import java.util.Scanner;

public class mava {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        // inserting student data
        map.put("Rahul", 101);
        map.put("Anita", 102);
        map.put("Kiran", 103);
        map.put("Sneha", 104);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name to search: ");
        String name = sc.nextLine();

        if(map.containsKey(name)){
            System.out.println("Roll Number: " + map.get(name));
        }
        else{
            System.out.println("Student not found");
        }
    }
}