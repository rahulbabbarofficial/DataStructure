/*
    Rotate given no by 180 degree and check the no is still same or not. (Write no in a paper and rotate the paper)
    168 after roatating 891 : Not Same.
    101 after roatating 101 : Same.
    6969 after roatating 6969 : Same.
    18 -> 81 : Not Same.
 */
 /*
   Solution : 
       1. Reverse the No. 168 -> 861
       2. Rotate each digit -> 8 9 1 , if any digit is invalid immediately return "not same" else rotate
       3. Check no. is same or not.
    
    Detail:
        1. Input No.
        2. 0,1,8,6,9 valid, 2,3,4,5,7 invalid.
        3. ReLogic1o.
        4. Rotate each digit.
        6. Check no is same or not.
 */

public class Java_Logic1 {

    public static void main(String ar[]) {
        System.out.println(isRoratedNoSameOrNot(191));

        System.out.println(isRoratedNoSameOrNot(161));

        System.out.println(isRoratedNoSameOrNot(101));

        System.out.println(isRoratedNoSameOrNot(6969));

        System.out.println(isRoratedNoSameOrNot(4871));
    }

    private static String isRoratedNoSameOrNot(int no) {
        System.out.println("input No. : " + no);
        return "Same";
    }
}
