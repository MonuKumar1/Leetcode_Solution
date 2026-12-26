class Solution {
    private Integer[][] dp;

    private int solve(String colors, int[] time, int ind, Character last) {
        if (ind == time.length) return 0;

        int key = (last == null) ? 0 : last - 'a' + 1;
        if (dp[ind][key] != null) return dp[ind][key];

        char curr = colors.charAt(ind);

        int best = time[ind] + solve(colors, time, ind + 1, last);

        if (last == null || curr != last) {
            best = Math.min(best, solve(colors, time, ind + 1, curr));
        }
        return dp[ind][key] = best;
    }

    public int minCost(String colors, int[] neededTime) {
        dp = new Integer[colors.length()][27];
        return solve(colors, neededTime, 0, null);
    }
}