class Solution {

    public int totalFruit(int[] fruits) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        int n = fruits.length;
        int j=0;
        int ans =0;
        for(int i=0;i<n;i++){
            mp.merge(fruits[i],1,Integer::sum);
            while(mp.size()>2 && j<i){
                mp.merge(fruits[j],-1,Integer::sum);
                if(mp.get(fruits[j])==0){
                    mp.remove(fruits[j]);
                }
                j++;
            }
            ans = Math.max(ans,i-j+1);

        }
        return ans;
        
    }
}



