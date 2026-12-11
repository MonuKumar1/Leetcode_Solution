class Solution {

    public String longestDiverseString(int a, int b, int c) {

        StringBuilder ans = new StringBuilder();
        HashMap<String, Integer> mp = new HashMap<>();
        mp.put("a", a);
        mp.put("b", b);
        mp.put("c", c);
        String last = "";
        while (a > 0 || b > 0 || c > 0) {
            int a_count = 0, b_count = 0, c_count = 0;
            String maxi1 = "";
            for (var x : mp.entrySet()) {
                if (x.getKey().equals("a"))
                    a_count = x.getValue();
                if (x.getKey().equals("b"))
                    b_count = x.getValue();
                if (x.getKey().equals("c"))
                    c_count = x.getValue();
            }
            if (a_count >= 2 && a_count >= b_count && a_count >= c_count
                    && (last.equals("") || (!last.equals("a") && !last.equals("aa")))) {
                ans.append("aa");
                last = "aa";
                mp.put("a", a_count - 2);
                a = a - 2;
            } else if (b_count >= 2 && b_count >= a_count && b_count >= c_count
                    && (last.equals("") || (!last.equals("b") && !last.equals("bb")))) {
                ans.append("bb");
                last = "bb";
                mp.put("b", b_count - 2);
                b = b - 2;
            } else if (c_count >= 2 && c_count >= a_count && c_count >= b_count
                    && (last.equals("") || (!last.equals("c") && !last.equals("cc")))) {
                ans.append("cc");
                last = "cc";
                mp.put("c", c_count - 2);
                c = c - 2;
            } else if (a_count >= 1 && !last.equals("aa")) {
                ans.append("a");
                last = "a";
                mp.put("a", a_count - 1);
                a = a - 1;

            } else if (b_count >= 1 && !last.equals("bb")) {
                ans.append("b");
                last = "b";
                mp.put("b", b_count - 1);
                b -= 1;

            } else if (c_count >= 1 && !last.equals("cc")) {
                ans.append("c");
                last = "c";
                mp.put("c", c_count - 1);
                c -= 1;

            } else
                break;

        }

        return ans.toString();

    }
}