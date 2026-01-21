package dsa.searching;

import java.util.Arrays;

public class BinarySearch {
    static void main(String[] args) {
        int [] arr = {2,7,11,15};
        int target = 15;
        int [] nums = {3,2,4};
        int element = 2;
        System.out.println(binarysearch(arr,target));
        System.out.println(binarysearch(arr,22));
        System.out.println(binarysearch(nums,element));

    }
    static int binarysearch(int [] arr, int target){
        int start = 0;
        int last = arr.length - 1;

        while(start <= last){
            int mid = start + (last - start ) / 2;
            if (target < arr[mid]){
                last = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            }else{
                return mid;
            }
        }
        return -1;
    }

}
