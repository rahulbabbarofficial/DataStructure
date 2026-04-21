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

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

public class Logi {

  public static void main(String ar[]) {
    System.out.println(intersection(new int[]{1, 2, 2, 1}, new int[]{2, 2}));
    System.out.println(intersection(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}));

  }
  private static int[] intersection(int[] nums1, int[] nums2) {
    int[] sArr = nums1;
    int[] lArr = nums2;
    if (nums2.length < nums1.length) {
      sArr = nums2;
      lArr = nums1;
    }
    int i = 0;
    int j = 0;
    Set<Integer> s = new HashSet<Integer>();
    while (i < sArr.length) {
      if (sArr[i] == lArr[j]) {
        s.add(sArr[i]);
        i++;
        j++;
        continue;
      }
      while (lArr[j] < sArr[i] && j < lArr.length) {
        j++;
      }
      while (i > 0 && sArr[i] == sArr[i - 1]) {
        i++;
        continue;
      }
    }
    return null;
  }
}
