/*
3. Find any two elements in array whose sum will be x.

 */
import java.util.*;

public class Logic1 {

    public static void main(String[] args) {
        System.out.println(Arrays.toString(subArraySum(new int[]{1, 2, 3, 4, 5}, 12)));
    }

    public static int[] subArraySum(int[] nums, int k) {
        for(int i=0;i<nums.length;i++){
            int sum = 0;
            for(int j=i;j<nums.length;j++){
                sum = sum + nums[j];
                if(sum == k){
                    return subArray(nums, i, j);
                }
            }
        }
        return new int[0];
    }

    static int[] subArray(int[] arr, int start, int end){
//        System.out.println(start+" "+end);
        int[] a = new int[end - start+1];
        for(int i = 0; i < end - start+1; i++){
            a[i] = arr[i + start];
        }
        return a;
    }
}
