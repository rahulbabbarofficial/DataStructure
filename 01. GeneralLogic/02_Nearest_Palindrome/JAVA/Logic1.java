/*
    2. Find the closest palindrome of given no.
    e.g.    112 -> all closest palindrome, 111, 99, 101, 121 -> closest is 111
            the difference should be minimum.

            1234 -> 1221 is the closest palindrome
 */Logic12
 /*
    Solution: Brute Force
        No. 112
        add +1 (113)  check no is palindrome or not
        add -1 (111) check no is palindrome or not ->>> Palindrome
        add +2 (114)  check no is palindrome or not
        add -2 (109) check no is palindrome or not
 */

public class Logic1 {

    public static void main(String[] args) {
        System.out.println(closestPalindrome(102));
        System.out.println(closestPalindrome(112));
        System.out.println(closestPalindrome(114));
    }

    public static int closestPalindrome(int no) {
        System.out.print(no+ " -> ");
        int n = 0;
        boolean found = false;
        while (!found && (no - n) > 0) {
            System.out.printf("n = %d, ", n);
            if (isPalindrome(no + n)) {
                found = true;
                return no + n;
            }

            if (isPalindrome(no - n)) {
                found = true;
                return no - n;
            }
            n++;
        }
        return 1;
    }

    // no = 189
    public static boolean isPalindrome(int no) {
        int temp = 0;
        int tempNo = no;
        while (no > 0) {
            int t = no % 10; // 9, 8, 1
            temp = temp * 10 + t; // 9, 98, 981
            no = no / 10; // 18, 1, 0
        }
        return temp == tempNo;
    }

}
