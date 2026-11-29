class Solution {
    int[] parent;

    int findparent(int u) {
        if (parent[u] == u)
            return parent[u];

        return parent[u] = findparent(parent[u]);

    }

    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;

        parent = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < n; i++) {

            int u = findparent(edges[i][0]);
            int v = findparent(edges[i][1]);

            if (u != v) {
                parent[u] = v;
            } else
                return new int[] { edges[i][0], edges[i][1] };
        }

        return new int[] {};

    }
}