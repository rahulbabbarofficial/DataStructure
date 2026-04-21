/*
3. Find any two elements in array whose sum will be x.

 */

import java.util.*;

public class Logic2 {

    public static void main(String[] args) {
        System.out.println(isSumOfTwoDigitsExists(new int[]{1, 2, 3, 4, 5}, 6));
    }

    public static boolean isSumOfTwoDigitsExists(int[] a, int no) {
        ArrayList al = new ArrayList();
        for(int i = 0; i < a.length; i++){
            al.add(a[i]);
        }
        Collections.sort(al);
        int i = 0;
        int j = a.length - 1;
        while(i < j){
            int sum = a[i] + a[j];
            if(sum == no){
                return true;
            }
            if(sum < no){
                i++;
            }else{
                j--;
            }
        }
        return false;
    }
}
