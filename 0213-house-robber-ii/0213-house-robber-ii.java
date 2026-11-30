
class Solution {

    public int rob(int[] nums) {

        int n = nums.length;

        // Edge case: only one house
        if (n == 1) {
            return nums[0];
        }

        // Case 1: Exclude last house
        int case1 = robLinear(nums, 0, n - 2);

        // Case 2: Exclude first house
        int case2 = robLinear(nums, 1, n - 1);

        return Math.max(case1, case2);
    }

    private int robLinear(int[] nums, int start, int end) {

        int prev2 = 0;
        int prev1 = 0;

        for (int i = start; i <= end; i++) {

            // Pick current house
            int rob = nums[i] + prev2;

            // Do not pick current house
            int skip = prev1;

            int current = Math.max(rob, skip);

            // Update previous states
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
