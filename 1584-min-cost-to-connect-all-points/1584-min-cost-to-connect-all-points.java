class Solution {
    public int minCostConnectPoints(int[][] points) {
        int ans = 0;
        int n = points.length;
        Map<Integer, List<int[]>> map = new HashMap<>();
        for (int i = 0; i < n; i++)
            map.put(i, new ArrayList<>());
        for (int i = 0; i < n; i++) {
            int ax = points[i][0];
            int ay = points[i][1];
            for (int j = i + 1; j < n; j++) {
                int bx = points[j][0];
                int by = points[j][1];
                int dis = Math.abs(ax - bx) + Math.abs(ay - by);
                map.get(i).add(new int[]{dis, j});
                map.get(j).add(new int[]{dis, i});
            }
        }
        Set<Integer> set = new HashSet<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[]{0, 0}); //dist 0 and node 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int cost = curr[0];
            int nodep = curr[1];
            if (set.contains(nodep))
                continue;
            set.add(nodep);
            ans += cost;
            for (int[] i : map.get(nodep)) 
                if (!set.contains(i[1])) 
                    pq.offer(i);
        }
        return ans;
    }
}