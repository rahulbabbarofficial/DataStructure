/*
349. Intersection of Two Arrays (https://leetcode.com/problems/intersection-of-two-arrays/)
Given two integer arrays nums1 and nums2, return an array of their intersection. Each element in the result must be unique and you may return the result in any order.

Example 1:
    Input: nums1 = [1,2,2,1], nums2 = [2,2]
    Output: [2]

Example 2:
    Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
    Output: [9,4]
    Explanation: [4,9] is also accepted.
 */
 /*
   Solution :
   1. We should add any one array in set. and check other's elements one by one if they are exist in set or not, if yes then we will add in set and return;
 */

import java.util.HashSet;
import java.util.Set;

public class Logic2 {

  public static void main(String ar[]) {
    System.out.println(missingNumber(new int[]{1, 2, 0, 4}));
  }

  // XOR
  public static int missingNumber(int[] nums) {
    int n = nums.length;
    int ans = 0;
    for (int i = 1; i <= n; i++) {
      System.out.printf("ans(%d) ^ i(%d) = ", ans, i);
      ans = ans ^ i;
      System.out.println(ans);
    }
    System.out.println("======");
    for (int i = 0; i < nums.length; i++) {
      System.out.printf("ans(%d) ^ i(%d) = ", ans, nums[i]);
      ans = ans ^ nums[i];
      System.out.println(ans);
    }
    System.out.println("final = " + ans);
    return ans;
  }
}
