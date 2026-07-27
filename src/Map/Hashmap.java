package Map;
import java.util.HashMap;
import java.util.*;
public class Hashmap {
    public static void main(String[] args){
        HashMap<Integer,String>hm=new HashMap<Integer,String>();
        hm.put(1,"A");
        hm.put(2,"B");
        hm.put(3,"C");
        hm.put(4,"D");
        System.out.println(hm);
        System.out.println(hm.get(2));
        System.out.println(hm.get("niga"));
        Set<Integer> s=hm.keySet();
        for(int i:s){
            System.out.println(i+" "+hm.get(i));
        }

        LinkedHashMap<Integer,String> lms=new LinkedHashMap<Integer,String>();
        lms.put(1,"ennyagundya(veeresh)");
        lms.put(2,"vivek pawar");
        lms.put(3,"sanket mathpathi");
        lms.put(4,"veeresh 504");
        lms.put(5,"gourav");
        lms.put(6,"suhas redddy");
        Set<Integer> s1=lms.keySet();
        for(Integer i:s1){
            System.out.println(i+" "+lms.get(i));
        }
        TreeMap<String,Integer> ts=new TreeMap<String,Integer>();
        ts.put("ennyafundya",34);
        ts.put("veeresh",500);
        ts.put("veeresh nayak",504);
        ts.put("professor sanket",465);
        ts.put("gourav",464);
        Set<String> s8=ts.keySet();
        for(String r:s8){
            System.out.println(r+" "+ts.get(r));
        }


    }
}
