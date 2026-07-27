import java.util.PriorityQueue;

public class pq {
    public int findkth_element(int nums[],int k){
        PriorityQueue<Integer> minHeap=new PriorityQueue<>();
        for(int num:nums){
            minHeap.add(num);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }
    public static void main(String[] args){
        int nums[]={3,2,1,5,6,4};
        int k=2;
        pq p1=new pq();
        System.out.println(p1.findkth_element(nums,k));
    }
}
