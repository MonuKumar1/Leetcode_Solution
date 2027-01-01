class Solution {
    public String decodeString(String s) {
       int n = s.length();
        Deque<StringBuilder> stc = new ArrayDeque<>(); 
        Deque<Integer> std = new ArrayDeque<>();       
        StringBuilder curr = new StringBuilder();     
        int num = 0;
        int i = 0;

        while (i < n) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                num = num * 10 + (ch - '0');    
            } else if (ch == '[') {
                std.push(num);
                stc.push(curr);
                num = 0;
                curr = new StringBuilder();
            } else if (ch == ']') {
                int rep = std.pop();
                StringBuilder prev = stc.pop();
                while (rep-- > 0) {
                    prev.append(curr);
                }
                curr = prev;
            } else {
                curr.append(ch);
            }
            i++;
        }

        return curr.toString();
    }
}