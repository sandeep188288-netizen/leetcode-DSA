class Solution {
    public long count(int i, int[] nums, int x, int prev, long[][] dp) {
        if(i == nums.length) return 0;
        if(dp[i][prev] != -1) return dp[i][prev];
        long skip = count(i+1, nums, x, prev, dp);
        long pick;
        if(nums[i] % 2 == prev) {
            pick = nums[i] + count(i+1, nums, x, nums[i] % 2, dp);
        }
        else {
            pick = nums[i] - x + count(i+1, nums, x, nums[i] % 2, dp);
        }
        return dp[i][prev] = Math.max(skip, pick);
    }
    public long maxScore(int[] nums, int x) {
        long[][] dp = new long[nums.length][2];
        for(int i = 0; i < dp.length; i++)
            Arrays.fill(dp[i], -1);
        return nums[0] + count(1, nums, x, nums[0] % 2, dp);
    }
}