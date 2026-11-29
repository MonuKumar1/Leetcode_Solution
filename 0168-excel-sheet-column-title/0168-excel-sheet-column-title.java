class Solution {
    public String convertToTitle(int n) {
        StringBuilder s = new StringBuilder();

        while (n > 0) {
            // System.out.println(n + " " + ((char) ('A' + (n % 26) - 1)));
            if (n % 26 != 0)
                s.append((char) ('A' + (n % 26) - 1));
            else {
                s.append('Z');
                n--;
            }
            n /= 26;

        }
        String ans = s.reverse().toString();
        return ans;
    }
}