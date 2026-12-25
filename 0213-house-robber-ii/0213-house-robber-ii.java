class Solution {
    public int amount(int[] nums, int i, int end, int[] dp) {
        if(i > end) return 0;
        if(dp[i] != -1) return dp[i];

        int take = nums[i] + amount(nums, i+2, end, dp);
        int skip = amount(nums, i+1, end, dp);

        return dp[i] = Math.max(take, skip);
    }

    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        int first = amount(nums, 0, n-2, dp);

        Arrays.fill(dp, -1);

        int second = amount(nums, 1, n-1, dp);

        return Math.max(first, second);
    }
}