import java.util.Arrays;
import java.util.Collections;

public class intege {
    public int array(int[] nums,int k){
        Integer[] arr=new Integer[nums.length];

        for(int i=0;i<arr.length;i++){
            arr[i]=nums[i];
        }
        Arrays.sort(arr, Collections.reverseOrder());
        return arr[k-1];
    }
    public static void main(String[] args){
        intege ig=new intege();
         int nums[] = {3,2,3,1,2,4,5,5,6};
         int key=4;
         System.out.println(ig.array(nums,key));

    }
}
