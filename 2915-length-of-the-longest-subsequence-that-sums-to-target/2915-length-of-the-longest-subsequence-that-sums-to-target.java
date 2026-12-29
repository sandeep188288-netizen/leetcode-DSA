class Solution {
    public int count(int i, int[] nums, int target, int[][] dp) {
        if(i == nums.length) {
            if(target == 0) return 0;
            return Integer.MIN_VALUE;
        }

        if(dp[i][target] != -1) return dp[i][target];

        int skip = count(i+1, nums, target, dp);

        int pick = Integer.MIN_VALUE;
        if(target >= nums[i]) {
            pick = 1 + count(i+1, nums, target-nums[i], dp);
        }

        return dp[i][target] = Math.max(skip, pick);
    }

    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int[][] dp = new int[nums.size()][target+1];

        for(int i = 0; i < dp.length; i++)
            Arrays.fill(dp[i], -1);

        int ans = count(0, nums.stream().mapToInt(Integer::intValue).toArray(), target, dp);

        return ans < 0 ? -1 : ans;
    }
} 