package leetcode.arrays;

import java.util.Arrays;

public class LC01_TwoSum {
    static void main(String[] args) {
        int [] arr = {2,7,11,15};
        int target = 9;
        int [] nums = {3,2,4};
        int element = 6;
        int [] ans = index(nums, element);
        System.out.println(Arrays.toString(ans));

    }
    static int[] index(int[] nums, int target){

        if (nums.length == 0){
            return new int[]{-1, -1};
        }

        for(int i = 0; i < nums.length; i++){
            int element = nums[i];
            int total = 0;
            for (int j = 0; j<nums.length; j++){
                total = element + nums[j];
                if (total == target && i !=j){
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};

    }

}
