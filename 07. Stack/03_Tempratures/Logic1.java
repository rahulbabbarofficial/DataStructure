/*
Given an array of integers temperatures represents the daily temperatures, return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature. If there is no future day for which this is possible, keep answer[i] == 0 instead.

Example 1:

Input: temperatures = [73,74,75,71,69,72,76,73]
Output: [1,1,4,2,1,1,0,0]
Example 2:

Input: temperatures = [30,40,50,60]
Output: [1,1,1,0]
Example 3:

Input: temperatures = [30,60,90]
Output: [1,1,0]
 

Constraints:

1 <= temperatures.length <= 105
30 <= temperatures[i] <= 100

*/

import java.util.*;

public class Logic1 {

    public static void main(String ar[]) {
        System.out.println(Arrays.toString(dailyTemperatures(new int[]{73,74,75,71,69,72,76,73})));
        System.out.println(Arrays.toString(dailyTemperatures(new int[]{2,4})));
    }

   public static int[] dailyTemperatures(int[] temperatures) {
           int[] a = new int[temperatures.length];
   
           Stack<Integer> stack = new Stack<>();
           Map<Integer,Integer> indexes = new HashMap<>();
   
           for(int i = 0; i < temperatures.length; i++){
   
               while(!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]){
                   int index = stack.pop();
                   indexes.put(index, i - index);
               }
               stack.push(i);
           }
   
           for(int i = 0; i < a.length; i++) {
               a[i] = indexes.getOrDefault(i,0);
           }
           return a;
       }
}
