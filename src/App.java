import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        /**
         * Given an array of integers nums sorted in non-decreasing order, find the
         * starting and ending position of a given target value.
         * 
         * If target is not found in the array, return [-1, -1].
         * 
         * You must write an algorithm with O(log n) runtime complexity.
         * 
         * 
         * 
         * Example 1:
         * 
         * Input: nums = [5,7,7,8,8,10], target = 8
         * Output: [3,4]
         * 
         * Example 2:
         * 
         * Input: nums = [5,7,7,8,8,10], target = 6
         * Output: [-1,-1]
         * 
         * Example 3:
         * 
         * Input: nums = [], target = 0
         * Output: [-1,-1]
         * 
         */
        System.out.println("Hello, World!");
        int[] nums = { 5, 7, 7, 8, 8, 10 };
        int target = 8;
        Solution solution = new Solution();
        int[] result = solution.searchRange(nums, target);
        System.out.println("The given input array is: " + Arrays.toString(nums)
                + " and the first occurance and last occurance of target: " + target + " is: "
                + Arrays.toString(result));
    }
}
