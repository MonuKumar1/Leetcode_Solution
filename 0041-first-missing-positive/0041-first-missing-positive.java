class Solution {
    public int firstMissingPositive(int[] nums) {
        
        int n = nums.length;
        boolean oneP=false;

        for(int i =0;i<n;i++){

            if(nums[i]==1)oneP=true;
            if(nums[i]<=0 || nums[i]>n)nums[i]=1;

        }

        if(!oneP)return 1;

        for(int i=0;i<n;i++){
            
            int x = Math.abs(nums[i]);
            if(x==n)nums[0]=-1*x;
           else nums[x]= -1* Math.abs(nums[x]);

        }



        for(int i=1;i<n;i++){
            System.out.print(nums[i]+" ");
            if(nums[i]>0 )return i;
        }

        return nums[0]>0?n:n+1;



    }
}
//0,1,2
//1,2,0
//check if one is there--
// 1,-2,0
//1,-2,0
//1,-2,0