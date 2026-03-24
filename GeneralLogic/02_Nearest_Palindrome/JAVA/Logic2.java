/*
    2. Find the closest palindrome of given no.
    e.g.    112 -> all closest palindrome, 111, 99, 101, 121 -> closest is 111
            the difference should be minimum.

            1234 -> 1221 is the closest palindrome
*/
/*
    Solution: 
        - Find the boundary of palindromes
            1. (no of digits - 1) Find the highest, e.g. 1234 -> 999
            2. (no of digits + 1), Find the minimum, e.g. 1234 -> 10001
        
        - Divide in half and Mirror the No.
         1234 -> 12 | 21 -> 1221
         12345 -> 123 | 21 -> 12321
        
        - Increase and Decrease by 1 in half no. and mirror it.
        1234
            12 | 21 -> 1221
            13 | 31 -> 1331
            11 -> 11 -> 1111

        12345
            123 | 21 -> 12321
            124 | 21 -> 12421
            122 | 21 -> 12221

        FINAL :
            Subtract all 5 from actual no. 1234
                1234 - 999 = 235
                1234 - 10001 = -8767
                1234 - 1221 = 13 -> ANSWER
                1234 - 1331 = 97
                1234 - 1441 = 207

            Subtract all 5 from actual no. 12345
                12345 - 9999 = 2346
                12345 - 100001 = -87656
                12345 - 12321 = -24 -> ANSWER
                12345 - 13331 = -987
                12345 - 14341 = 1996

*/

public class Logic2 {
    
}
