class Solution {
    public long maxAlternatingSum(int[] nums) {

        long even = 0;
        long odd = Long.MIN_VALUE;

        for (int num : nums) {

            long newEven = even;

            if (odd != Long.MIN_VALUE) {
                newEven = Math.max(even, odd - num);
            }

            long newOdd = Math.max(odd, even + num);

            even = newEven;
            odd = newOdd;
        }

        return Math.max(even, odd);
    }
}