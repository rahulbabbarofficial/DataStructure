/*
3. Find any two elements in array whose sum will be x.

 */

import java.util.*;

public class Logic2 {

    public static void main(String[] args) {
        rotateKtimesSol2(new int[]{1, 2, 3, 4, 5}, 2);
    }

    public static void rotateKtimesSol2(int[] nums, int k) {
       if(nums.length == 0) return; 
       
       k = k % nums.length;

       // reverse all elements
        int last = nums.length - 1;
        for(int i = 0;i<nums.length/2 ; i++){
            int temp = nums[i];
            nums[i] = nums[last];
            nums[last--] = temp;    
        }
        System.out.println(Arrays.toString(nums));

        // reverse k elements
        last = k-1;
        for(int i = 0; i < (k/2) ; i++){
            int temp = nums[i];
            nums[i] = nums[last];
            nums[last--] = temp;
        }
        System.out.println(Arrays.toString(nums));

        // reverse rest(length-k) elements
        last = nums.length-1;
        int start = k;
        for(int i=0; i < (nums.length - k)/2;i++){
            int temp = nums[start];
            nums[start++] = nums[last];
            nums[last--] = temp;
        }
        System.out.println(Arrays.toString(nums));
    }
}
