class Solution {
    int dp[][];
    int maxi;
    int solve(int tar, int ind){
        if(tar==0){
            return 0;
        } 
        if(dp[tar][ind]!=-1)return dp[tar][ind];
        if(tar<0 || ind>Math.sqrt(tar))return maxi;

        int taken = maxi;
        if(tar-ind*ind>=0)taken=1+solve(tar-ind*ind,ind);
        int nottaken = solve(tar,ind+1);

        return dp[tar][ind] = Math.min(taken,nottaken);

       
    }
    public int numSquares(int n) {
        if(n==1)return 1;

        dp = new int [n+1][(int)Math.sqrt(n)+2];
        maxi = n+1;
        for(var x:dp){
            Arrays.fill(x,-1);
        }
        return solve(n,1);
            
    }
}