/*
76. Minimum Window Substring
Given two strings s and t of lengths m and n respectively, return the minimum window substring of s such that every character in t (including duplicates) is included in the window. If there is no such substring, return the empty string "".

The testcases will be generated such that the answer is unique.

Example 1:

Input: s = "ADOBECODEBANC", t = "ABC"
Output: "BANC"
Explanation: The minimum window substring "BANC" includes 'A', 'B', and 'C' from string t.

Example 2:

Input: s = "a", t = "a"
Output: "a"
Explanation: The entire string s is the minimum window.
Example 3:

Input: s = "a", t = "aa"
Output: ""
Explanation: Both 'a's from t must be included in the window.
Since the largest window of s only has one 'a', return empty string.
 
 */
 /*
Solution:
    1. Store elements in map and compare given map of t if all exists then shrink the winodw.
    2. You can reduce loop of checking all characters in both of the maps by using counter variable.

 */

import java.util.HashMap;
import java.util.Map;


public class Logic1 {

    public static void main(String ar[]) {
        System.out.println(minWindow("ADOBECODEBANC","ABC"));
    }
    
     public static String minWindow(String s, String t) {
        int min = Integer.MAX_VALUE;
        Map<Character, Integer> map = new HashMap<>();
        Map<Character, Integer> created = new HashMap<>();
        for(int i = 0; i < t.length(); i++) {
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i),0)+1);
        }
        System.out.println(map);
        int start = -1;
        int l = 0;
        for(int r = 0; r < s.length(); r++) {
            // a[r] key exists in t string then add counter in new Map(created)
            if(map.containsKey(s.charAt(r))) {
                created.put(s.charAt(r), created.getOrDefault(s.charAt(r), 0) + 1);

                while(isAllExists(map,created)){
                    if((r - l + 1) < min) {
                        min = (r-l+1);
                        start = l;
                    }
                    created.put(s.charAt(l), created.getOrDefault(s.charAt(l), 0) - 1);
                    l++;
                }
            }
        }

        return min == Integer.MAX_VALUE ? "" : s.substring(start,start+min);
    }

    public boolean isAllExists(Map<Character,Integer> original, Map<Character,Integer> created){
        for(Map.Entry<Character,Integer> e : original.entrySet()){
            if(created.get(e.getKey()) == null || created.get(e.getKey()) < e.getValue()){
                return false;
            }
        }
        return true;
    }
}
