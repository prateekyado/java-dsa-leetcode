package leetcode.searching;

public class LC704_BinarySearch {
    static void main(String[] args) {
        int[] arr = {-1,0,3,5,9,12};
        int element = 9;
        System.out.println(search(arr,element));

    }
    static int search(int[] nums, int target) {
        int start = 0;
        int last = nums.length - 1;

        while(start <= last){
            int mid = start + (last - start ) / 2;
            if (target < nums[mid]){
                last = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            }else{
                return mid;
            }
        }
        return -1;

    }
}
