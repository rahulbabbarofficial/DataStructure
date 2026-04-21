/*
3. Find any two elements in array whose sum will be x.

 */
import java.util.*;

public class Logic1 {

    public static void main(String[] args) {
        rotateKtimesSol1(new int[]{1, 2, 3, 4, 5}, 12);
        rotateKtimesSol2(new int[]{1, 2, 3, 4, 5}, 12);
    }

    public static void rotateKtimesSol1(int[] nums, int k) {
       if(nums.length == 0) return; 
        // time complexity O(k X n)

        for(int j = 1; j <= k; j++){
            int n = nums[nums.length-1];

            //shift elements 1 by 1 from right
            for (int i = nums.length-1; i > 0; i--){
                nums[i] = nums[i-1];
            }
            nums[0] = n;
        }
        System.out.println(Arrays.toString(nums));
    }

    public static void rotateKtimesSol2(int[] nums, int k) {
       if(nums.length == 0) return; 
       
       k = k % nums.length;
        // O(n) extra space
        int[] a = new int[k];
        // copy all k elemnets in a
        for(int j = 0; j < k; j++){
            a[j] = nums[(nums.length - k) + j];
        }

        //shift elements after k indexes
        for(int i = nums.length-1; i >= k; i--){
            nums[i] = nums[i-k];
        }

        //copy from a to existing array
        for(int j = 0 ; j < k; j++){
            nums[j] = a[j];
        }

        System.out.println(Arrays.toString(nums));
    }
}
