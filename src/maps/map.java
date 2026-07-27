package maps;

import java.util.HashMap;

public class map {
    public static void main(String[] args) {
        HashMap hm = new HashMap<>();
        hm.put(12,"ranga");
        hm.put(22,"amnga");
        hm.put(122,"langa");
        System.out.println(hm.get(12));
        System.out.println(hm.get(22));
        System.out.println(hm.get(122));
        System.out.println(hm.containsKey(122));
        System.out.println(hm.containsKey(122));
        System.out.println(hm.containsValue("ranga"));
        System.out.println(hm.containsValue("langa"));
        System.out.println(hm.isEmpty());
        System.out.println(hm);
        System.out.println(hm.remove(12));
        System.out.println(hm);
        hm.clear();
        System.out.println(hm);

    }
}
