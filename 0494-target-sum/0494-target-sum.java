
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for(int x : nums) sum += x;

        if(Math.abs(target) > sum) return 0;
        if((sum + target) % 2 != 0) return 0;

        int n = nums.length;
        int s = (sum + target) / 2;

        int[][] dp = new int[n][s + 1];

        for(int i = 0; i < n; i++)
            Arrays.fill(dp[i], -1);

        return subset(0, nums, s, dp);
    }

    public int subset(int i, int[] arr, int target, int[][] dp) {
        if(i == arr.length) {
            if(target == 0) return 1;
            else return 0;
        }

        if(dp[i][target] != -1)
            return dp[i][target];

        int skip = subset(i + 1, arr, target, dp);

        int pick = 0;

        if(target - arr[i] >= 0)
            pick = subset(i + 1, arr, target - arr[i], dp);

        return dp[i][target] = pick + skip;
    }
}
