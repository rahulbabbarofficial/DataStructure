/*
    1. Check If all characters in String are vowel or not.
    "abcde" -> false
    "aviva" -> true
 */
 /*
    Solution: Brute Force
        check each character till end, if it is 'a','e','i','o','u'
        at any point if not then say 'false'.
        at the end we can say 'true'.
        
 */

public class Logic1 {

    public static void main(String[] args) {
        System.out.println(areAllVowels("aviva"));
        System.out.println(areAllVowels("onion"));
        System.out.println(areAllVowels("aou"));
    }

    public static boolean areAllVowels(String s) {
        System.out.printf("%s -> ", s);
        if (s == null) {
            return false;
        }

        for (int i = 0; i < s.length(); i++) {
            if ("aeiou".indexOf(s.charAt(i)) < 0) {
                return false;
            }
        }
        return true;
    }

}
