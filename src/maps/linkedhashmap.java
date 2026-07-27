package maps;

import java.util.LinkedHashMap;
import java.util.Set;

public class linkedhashmap {
    public static void main(String[] args){
        LinkedHashMap<Integer,String> lhm=new LinkedHashMap();
        lhm.put(10,"java");
        lhm.put(30,"sql");
        lhm.put(20,"web");
        Set<Integer> s=lhm.keySet();
        for(int key:s){
            System.out.println(key);
        }
        LinkedHashMap<Integer,Float> lm=new LinkedHashMap();
        lm.put(12,12.12f);
        lm.put(11,912f);
        lm.put(18,13.1233f);
        lm.put(19,122.162f);
        Set<Integer> h=lm.keySet();
        for(int i:h){
            System.out.println(i);
        }
        LinkedHashMap<String,Integer> bsdk=new LinkedHashMap();
        bsdk.put("langa",55);
        bsdk.put("randke",555455);
        bsdk.put("manga",989967);
        Set<String> sl=bsdk.keySet();
        for(String u:sl){
            System.out.println(u);
        }


    }
}
