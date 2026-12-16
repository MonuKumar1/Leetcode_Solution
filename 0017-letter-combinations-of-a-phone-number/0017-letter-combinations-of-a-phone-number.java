class Solution {
    List<String> ans;
    String[] keys;

    void solve(String digits,int ind,StringBuilder s){

        if(ind == digits.length()){
            ans.add(s.toString());
            return;
        }

        String vals = keys[digits.charAt(ind)-'0'];

        for(int i=0;i<vals.length();i++){

            s.append(vals.charAt(i));
            solve(digits,ind+1,s);
            s.deleteCharAt(s.length()-1);

        }

    }


    public List<String> letterCombinations(String digits) {
        ans = new ArrayList<>();
       keys= new String[]{"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        StringBuilder s= new StringBuilder();
        solve(digits,0,s);

        return ans;


        
    }
}