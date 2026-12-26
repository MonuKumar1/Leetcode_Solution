class Solution {
    public int maxProduct(int[] nums) {
        
         int maxi = nums[0],mini=nums[0];
        int ans=maxi;
        for(int i=1;i<nums.length;i++){
           int val = nums[i];
           int temp = mini;
           mini = Math.min(mini* val, Math.min(maxi*val,val));
           maxi = Math.max(temp*val,Math.max(maxi*val,val));
           ans = Math.max(ans,maxi);
        }
        return ans;

        
    }
}