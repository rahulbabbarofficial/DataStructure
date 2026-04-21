
import java.util.*;

public class Logic1 {

    public static void main(String ar[]) {
        System.out.println(longestOnes(new int[]{0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1}, 3));
    }

     public static int longestOnes(int[] nums, int k) {
        
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length;i++) {
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        int left=0;
        int zeroes = 0;
        int max = 0;
        for(int right = 0; right < nums.length; right++){
            
            System.out.printf("%d [%d]\t", nums[right], right);
            if(nums[right] == 0){
                zeroes++;
            }
            while(zeroes > k) {
                if(nums[left] == 0){
                    zeroes--;                    
                }
                left++;
            }
            if(max < (right-left+1)){
                max = (right-left+1);
            }
            System.out.printf("count=%d, right=%d, left=%d, zeroes=%d\n",max,right,left, zeroes);
        }
        return max;
    }
}
