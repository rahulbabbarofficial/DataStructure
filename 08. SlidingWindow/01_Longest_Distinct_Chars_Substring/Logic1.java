/*
1. 
(340). Longest Substring with At Most K Distinct Characters 
© Topics tO Companies
Given a strings and an integer k, return the length of the longest substring of s that contains at most k distinct characters.

Example 1:
Input: s = "eceba", k = 2
Output: 3
Explanation: The substring is "ece" with length 3.

Example 2:
Input: s = "aa", k = 1
Output: 2
Explanation: The substring is "aa" with length 2.


*/
/*
Solution:
*/

import java.util.*;

public class Logic1 {

    public static void main(String ar[]) {
        System.out.println(longestDistinctSubstringCount("abcbbdb", 2));
        System.out.println(longestDistinctSubstring("abcbbdb", 2));
    }

    public static int longestDistinctSubstringCount(String str, int k){
        if(str == null) return 0;

        Map<Character,Integer> changes = new HashMap<>();
        for(char c : str.toCharArray()) {
            changes.put(c,changes.getOrDefault(c,0)+1);
        }

        if(changes.size() == k){
            return str.length();
        }

        int left = 0;
        int max = 0;
        int maxLeft = 0;
        int maxRight = 0;

        changes.clear();
        for(int right = 0; right < str.length(); right++){
            
            // add or increament frequence of char in map on every position
            changes.put(str.charAt(right),changes.getOrDefault(str.charAt(right),0)+1);

            // shift window from left;
            // check size of map if greater than k then decrease frequence or remove char from map untile size == k
            while(changes.size() > k){
                Integer freq = changes.get(str.charAt(left));
                if(freq == 1){
                    changes.remove(str.charAt(left));
                }else{
                     changes.put(str.charAt(right),changes.get(str.charAt(right)) - 1);
                }
                left++;
            }
            
            if(max < right - left + 1){
                max = right - left + 1;
                maxLeft = left;
                maxRight = right;
            }

        }
        return max;

    }

    public static String longestDistinctSubstring(String str, int k){
        if(str == null) return null;

        Map<Character,Integer> changes = new HashMap<>();
        for(char c : str.toCharArray()) {
            changes.put(c,changes.getOrDefault(c,0)+1);
        }

        if(changes.size() == k){
            return str;
        }

        int left = 0;
        int max = 0;
        int maxLeft = 0;
        int maxRight = 0;

        changes.clear();
        for(int right = 0; right < str.length(); right++){
            
            // add or increament frequence of char in map on every position
            changes.put(str.charAt(right),changes.getOrDefault(str.charAt(right),0)+1);

            // shift window from left;
            // check size of map if greater than k then decrease frequence or remove char from map untile size == k
            while(changes.size() > k){
                Integer freq = changes.get(str.charAt(left));
                if(freq == 1){
                    changes.remove(str.charAt(left));
                }else{
                     changes.put(str.charAt(right),changes.get(str.charAt(right)) - 1);
                }
                left++;
            }
            
            // check max 
            if(max < right - left + 1){
                max = right - left + 1;
                maxLeft = left;
                maxRight = right;
            }

        }
        return str.substring(maxLeft,maxRight+1);

    }
   
}
