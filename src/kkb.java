import Map.Hashmap;
import java.util.*;
public class kkb {
    public boolean duplicate(int nums[],int k){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<=nums.length;i++){
            if(map.containsKey(nums[i])){
                if(i-map.get(nums[i])<=k)
                    return true;
            }
            map.put(nums[i],i);
        }
        return false;
    }
    public static void main(String[] args){
        int nums[]={1,2,3,1};
        int key=3;
        kkb b=new kkb();
        boolean b1=b.duplicate(nums,key);
        System.out.println(b1);
    }
}
