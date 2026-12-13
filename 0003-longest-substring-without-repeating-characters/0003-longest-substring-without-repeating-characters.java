class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int i = 0, j = 0;
        Set<Character> st = new HashSet<>();
        int ans = 0;
        while (j < n) {

            while (i < j && st.contains(s.charAt(j))) {

                st.remove(s.charAt(i));
                i++;

            }
            st.add(s.charAt(j));
            j++;
            ans = Math.max(j - i, ans);

        }
        return ans;
    }
}