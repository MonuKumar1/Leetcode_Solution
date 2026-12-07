
class Solution {
    public class Pair {
        double val;
        String str;

        public Pair(String str, double val) {
            this.val = val;
            this.str = str;
        }
    }

    public double[] calcEquation(List<List<String>> eqs, double[] val, List<List<String>> queries) {

        int n = eqs.size();

        HashMap<String, List<Pair>> adj = new HashMap<>();
        int i = 0;

        for (var lst : eqs) {
            String a = lst.get(0);
            String b = lst.get(1);
            double v = val[i++];

            adj.putIfAbsent(a, new ArrayList<>());
            adj.putIfAbsent(b, new ArrayList<>());

            adj.get(a).add(new Pair(b, v));
            adj.get(b).add(new Pair(a, 1.0 / v));
        }

        int qs = queries.size();
        double[] ans = new double[qs];

        for (int k = 0; k < qs; k++) {

            String qa = queries.get(k).get(0);
            String qb = queries.get(k).get(1);

            if (adj.get(qa) == null || adj.get(qb) == null) {
                ans[k] = -1.0;
                continue;
            }

            Queue<Pair> q = new LinkedList<>();
            q.add(new Pair(qa, 1));

            Set<String> st = new HashSet<>();
            st.add(qa);

            ans[k] = -1.0;

            while (!q.isEmpty()) {

                Pair node = q.poll();

                if (node.str.equals(qb)) { 
                    ans[k] = node.val;
                    break;
                }

                for (var x : adj.get(node.str)) {

                    if (st.contains(x.str)) continue;  ///IMPORTANT,cant put Pair in SET as it comapres references only

                    st.add(x.str);

                    q.offer(new Pair(x.str, node.val * x.val));
                }
            }
        }

        return ans;
    }
}
