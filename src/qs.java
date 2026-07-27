import java.util.Arrays;
import java.util.PriorityQueue;

public class qs {
    public int largest(int arr[], int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : arr) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }
        public static void main (String[]arg){
            int nums[] = {1,3,4,5,78};
            int key=2;
            qs q1=new qs();
            int n=q1.largest(nums,key);
            System.out.println(n);

        }
    }
