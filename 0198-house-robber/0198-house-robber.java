import java.util.*;

class Solution {

    private int func(int ind, int[] nums, int[] dp) {

        if (ind == 0)
            return nums[0];

        if (ind < 0)
            return 0;

        if (dp[ind] != -1)
            return dp[ind];

        int pick = nums[ind] + func(ind - 2, nums, dp);

        int nonPick = func(ind - 1, nums, dp);

        return dp[ind] = Math.max(pick, nonPick);
    }

    public int rob(int[] nums) {

        int n = nums.length;

        if (n == 1)
            return nums[0];

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return func(n - 1, nums, dp);
    }
}