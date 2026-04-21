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

public class Logic2 {

    public static void main(String ar[]) {
        System.out.println(minWindow("ADOBECODEBANC","ABC"));
    }
    
     public static String minWindow(String s, String t) {
        int min = Integer.MAX_VALUE;
        Map<Character, Integer> map = new HashMap<>();
        char[] t1 = t.toCharArray();
        for (int i = 0; i < t1.length; i++) {
            map.put(t1[i], map.getOrDefault(t1[i], 0) + 1);
        }
        int counter = t1.length;

        int start = -1;
        int l = 0;
        char[] s1 = s.toCharArray();
        for (int r = 0; r < s1.length; r++) {
            // a[r] key exists in t string then add counter in new Map(created)
            if (map.containsKey(s1[r])) {
                map.put(s1[r], map.get(s1[r]) - 1);
                if (map.get(s1[r]) >= 0)
                    counter--;

                while (counter == 0) {
                    if ((r - l + 1) < min) {
                        min = (r - l + 1);
                        start = l;
                    }
                    if (map.containsKey(s1[l])) {
                        map.put(s1[l], map.get(s1[l]) + 1);
                        if (map.get(s1[l]) > 0) {
                            counter++;
                        }
                    }
                    l++;
                }
            }
        }
        return min == Integer.MAX_VALUE ? "" : s.substring(start, start + min);
    }
    
}
