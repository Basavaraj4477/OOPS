import javax.xml.stream.events.StartDocument;
import java.util.Arrays;

public class fandl {
    public int[] fandl(int nums[], int target) {
        int first = findFirst(nums, target);
        int last = findLast(nums, target);
        return new int[]{first, last};
    }

    private int findFirst(int nums[], int target) {
        int first = 0;
        int last = nums.length - 1;
        int ans = -1;
        while (first <= last) {
            int mid = first + (last - first) / 2;
            if (nums[mid] == target) {
                ans = mid;
                last = mid - 1;
            } else if (nums[mid] < target) {
                first = mid + 1;
            } else {
                last = mid - 1;
            }
        }
        return ans;
    }

    private int findLast(int nums[], int target) {
        int low = 0;
        int ans = -1;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                ans = mid;
                high= mid - 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        fandl f1 = new fandl();
        int nums[] = {5, 7, 7, 8, 8, 10};
        int target = 8;
        int res[]=f1.fandl(nums,target);
        System.out.println(Arrays.toString(res));
    }
}
