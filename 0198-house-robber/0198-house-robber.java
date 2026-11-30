import java.util.Arrays;

class Solution {

    public int rob(int[] nums) {

        int[] memo = new int[nums.length];

        Arrays.fill(memo, -1);

        return solve(nums.length - 1, nums, memo);
    }

    private int solve(int i, int[] nums, int[] memo) {

        if (i < 0) {
            return 0;
        }

        if (memo[i] != -1) {
            return memo[i];
        }

        int rob = nums[i] + solve(i - 2, nums, memo);

        int skip = solve(i - 1, nums, memo);

        memo[i] = Math.max(rob, skip);

        return memo[i];
    }
}