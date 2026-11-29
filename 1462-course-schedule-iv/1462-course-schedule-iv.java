class Solution {
    public List<Boolean> checkIfPrerequisite(int nc, int[][] ps, int[][] queries) {

        List<List<Integer>> lst = new ArrayList<>();
        int n = ps.length;
        for (int i = 0; i < nc; i++) {
            lst.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            int a = ps[i][0], b = ps[i][1];
            lst.get(b).add(a);
        }
        List<Boolean> ans = new ArrayList<>();
        for (var x : queries) {

            int a = x[0];
            int b = x[1];

            Queue<Integer> q = new LinkedList<>();
            q.add(b);
            Set<Integer> st = new HashSet<>();
            Boolean flag = false;
            while (!q.isEmpty()) {

                Integer nodex = q.poll();
                if (nodex == a) {
                    flag = true;
                    break;
                }
                st.add(nodex);

                for (Integer node : lst.get(nodex)) {

                    if (!st.contains(node))
                        q.offer(node);
                }
            }
             ans.add(flag);
        }

        return ans;

    }
}