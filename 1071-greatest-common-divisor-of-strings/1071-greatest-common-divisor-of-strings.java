class Solution {


   int gcd(int a,int b){

        if(b==0)return a;

        return gcd(b,a%b);
    }

    public String gcdOfStrings(String str1, String str2) {
        
        if(!(str1+str2).equals(str2+str1))return "";

        int a = str1.length();
        int b = str2.length();

        int x = gcd(a,b);

        String ans = str1.substring(0,x);

        return ans;

    }
}