class Solution {
    int dp[][];
    int solve(int[] nums,int taken,int i){
        if(i>=nums.length)return 0;

        if(dp[i][taken+1]!=-1)return dp[i][taken+1];

        int take=0,nottake=0;
        nottake = solve(nums,taken,i+1);
        if(taken==-1 || nums[i]>nums[taken]){
            take = 1+solve(nums,i,i+1);
        }

        return dp[i][taken+1]=Math.max(take,nottake);

    }
    public int lengthOfLIS(int[] nums) {
        int n = nums.length; 
        dp = new int[n+1][n+1];
        for(var x:dp)
        Arrays.fill(x,-1);
        return solve(nums,-1,0);


    }
}