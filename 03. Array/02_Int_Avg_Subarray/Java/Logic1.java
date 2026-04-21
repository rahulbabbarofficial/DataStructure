/*
    Find if sub-array exists whose avg will be an Integer.
    [1, 2, 3, 4, 5] = (2 + 3 + 4) / 3 = 3 => true
    [1, 2, 3, 4, 5] = (3 + 4) / 2 = 3.5 => false
    

    These all are sub-arrays
    [0,1,2,3,4] indexes

    0,1
    0,1,2
    0,1,2,3
    0,1,2,3,4

    1,2
    1,2,3
    1,2,3,4

    2,3
    2,3,4

    3,4

    or in other way of patterns
    0,1,2,3,4 = [0,1] [0,1,2] [0,1,2,3] [0,1,2,3,4]
    1,2,3,4   = [1,2] [1,2,3] [1,2,3,4]
    2,3,4     = [2,3] [2,3,4]
    3,4       = [3,4]

 */

public class Logic1 {

    public static void main(String[] args) {
        System.out.println(isAvgSubarrayExists(new int[]{1, 2, 3, 4, 5}));
    }

    public static boolean isAvgSubarrayExists(int[] a) {
        for (int i = 0; i < a.length; i++) {
            int sum = a[i];
            int count = 1;
            for (int j = i + 1; j < a.length; j++) {
                if ((sum + a[j]) % count == 0) {
                    return true;
                }
                sum = sum + a[j];
                count++;
            }
        }
        return false;
    }
}
