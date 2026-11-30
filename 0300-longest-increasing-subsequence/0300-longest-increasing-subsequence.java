class Solution {
    public int lengthOfLIS(int[] nums) {

        int[] tails = new int[nums.length];
        int size = 0;

        for (int num : nums) {

            int left = 0;
            int right = size;

            // Find first element >= num
            while (left < right) {
                int mid = left + (right - left) / 2;

                if (tails[mid] < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            tails[left] = num;

            if (left == size) {
                size++;
            }
        }

        return size;
    }
}

//Using Dp


// class Solution {
//     public int lengthOfLIS(int[] nums) {
//         return solve(nums, 0, -1);
//     }

//     private int solve(int[] nums, int index, int prevIndex) {

//         // Base case
//         if (index == nums.length) {
//             return 0;
//         }

//         // Choice 1: Skip current element
//         int skip = solve(nums, index + 1, prevIndex);

//         // Choice 2: Pick current element
//         int pick = 0;

//         if (prevIndex == -1 || nums[index] > nums[prevIndex]) {
//             pick = 1 + solve(nums, index + 1, index);
//         }

//         return Math.max(pick, skip);
//     }
// }