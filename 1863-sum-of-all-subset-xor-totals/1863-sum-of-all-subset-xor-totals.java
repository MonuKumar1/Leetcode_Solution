class Solution {
    int sum;
    void solve(int ind,int []nums,int cur){
        sum+=cur;
        for(int i=ind;i<nums.length;i++){
            cur^=nums[i];
            solve(i+1,nums,cur);
            cur^=nums[i]; //backtrack
        }
    }
    public int subsetXORSum(int[] nums) {
         sum=0;
         solve(0,nums,0);
         return sum;
  
    }
}