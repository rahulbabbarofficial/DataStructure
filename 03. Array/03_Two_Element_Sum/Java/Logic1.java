/*
3. Find any two elements in array whose sum will be x.

 */

public class Logic1 {

    public static void main(String[] args) {
        System.out.println(isSumOfTwoDigitsExists(new int[]{1, 2, 3, 4, 5}, 12));
    }

    public static boolean isSumOfTwoDigitsExists(int[] a, int no) {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if ((a[i] + a[j]) == no) {
                    return true;
                }
            }
        }
        return false;
    }
}
