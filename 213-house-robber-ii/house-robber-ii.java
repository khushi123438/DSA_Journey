class Solution {

    public int rob(int[] nums) {
        int n = nums.length;

        if(n == 1) return nums[0];

        return Math.max(
            solve(nums, 0, n-2),
            solve(nums, 1, n-1)
        );
    }

    int solve(int[] nums, int start, int end) {
        int prev = 0, prev2 = 0;

        for(int i = start; i <= end; i++) {
            int pick = nums[i] + prev2;
            int notPick = prev;

            int curr = Math.max(pick, notPick);

            prev2 = prev;
            prev = curr;
        }

        return prev;
    }
}