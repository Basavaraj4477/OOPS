import java.lang.reflect.Array;
import java.util.Arrays;

public class hh1 {
    public int[] sort(int nums[]){
        int low=0;
        int mid=0;
        int high=nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                int temp=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp;
                low++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else{
                int temp=nums[mid];
                nums[mid]=nums[high];
                nums[high]=temp;
                high--;

            }
        }
return nums;
    }
    public static void main(String [] args){
        int nums[]={1,1,0,0};
        hh1 h1=new hh1();
        int result[]=h1.sort(nums);
        System.out.println(Arrays.toString(result));
    }
}
