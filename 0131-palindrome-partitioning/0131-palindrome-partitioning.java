class Solution {
    List<List<String>>ans;
    boolean isPalindromic(String str){
        int i=0,j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j))return false;
            i++;j--;
        }
        return true;
    }
    void solve(String s, int n, int ind,List<String>temp){

        if(ind==n){
            ans.add(new ArrayList<>(temp)); //important
            return;
        }

        for(int i=ind;i<n;i++){

            String str = s.substring(ind,i+1);
            if(isPalindromic(str)){
                temp.add(str);
                 solve(s,n,i+1,temp);
                 temp.remove(temp.size()-1);
            }
           
        }

    }
    

    public List<List<String>> partition(String s) {
        ans=new ArrayList<>();
        List<String>temp = new ArrayList<>();
        solve(s,s.length(),0,temp);
        return ans;
    }
}