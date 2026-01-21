package leetcode.searching;

public class LC35_SearchInsert {
    public static void main(String[] args) {
        int[] nums = {1,3,5,6};
        System.out.println(searchInsert(nums, 5));
        System.out.println(searchInsert(nums, 2));
        System.out.println(searchInsert(nums, 7));

    }
    static int searchInsert(int[] nums, int target) {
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
        for (int i = 0 ; i < nums.length; i++){
            if (target < nums[i]){
                return i;
            }
        }
        return nums.length;

    }

}
