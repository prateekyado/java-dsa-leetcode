package dsa.arrays;

import java.util.Arrays;
public class ReverseAltIndecies {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int[] num = {1,2,3,4,5};
        System.out.println(Arrays.toString(reverseAlt(num)));
        int [] ans = reverseAlt(arr);
        System.out.println(Arrays.toString(ans)); 
    }
    static int[] reverseAlt(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0 && i < arr.length-1) {
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
        }
        return arr;

    }

}