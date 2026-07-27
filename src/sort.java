import java.util.Arrays;

public class sort {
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
    public static void main(String[] arg){
        int nums[]={2,0,2,1,1,0};
        sort s1=new sort();
        int arr[]=s1.sort(nums);
        System.out.println(Arrays.toString(arr));
    }
}
