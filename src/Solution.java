public class Solution {

    public int[] searchRange(int[] nums, int target) {
        int first = this.findbound(nums, target, true);
        if (first == -1) {
            return new int[] { -1, -1 };
        }
        int last = this.findbound(nums, target, false);
        return new int[] { first, last };
    }

    private int findbound(int[] nums, int target, boolean isFirst) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;
            if (nums[mid] == target) {
                if (isFirst) {
                    /**
                     * If the mid value is at the start
                     * or
                     * if the value on left hand side of mid is not equal to the target
                     * then we have found first occurance
                     */
                    if (mid == start || nums[mid - 1] != target) {
                        return mid;
                    }
                    /**
                     * Why ? Because the first occurance HAS TO BE on indices less than mid pointer
                     * index.
                     */
                    end = mid - 1;
                } else {
                    /**
                     * Same reason as corresponding above condition but now in teh other direction
                     */
                    if (mid == end || nums[mid + 1] != target) {
                        return mid;
                    }
                    /**
                     * Same reason as above corresponding condition but now in the other direction.
                     */
                    start = mid + 1;
                }
            } else if (nums[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

}
