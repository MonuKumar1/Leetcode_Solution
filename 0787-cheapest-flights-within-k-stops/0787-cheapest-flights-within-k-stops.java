class Solution {

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        pq.offer(new int[] { 0, src, k + 1 }); // cost,destination,stops left

        Map<Integer, List<int[]>> mp = new HashMap<>();
        int dist[][] = new int[n][k + 2];
        for (var x : dist)
            Arrays.fill(x, Integer.MAX_VALUE);
        dist[src][k + 1] = 0;

        for (int i = 0; i < n; i++)
            mp.put(i, new ArrayList<>());

        for (var x : flights) {
            mp.get(x[0]).add(new int[] { x[1], x[2] });
        }

        while (pq.size() > 0) {
            int[] temp = pq.poll();

            int node = temp[1];
            int cost = temp[0];
            int stops = temp[2];

            if (node == dst) {
                return cost;
            }
            if (stops <= 0)
                continue;

            for (var x : mp.get(node)) {

                if (stops > 0 && dist[x[0]][stops - 1] > x[1] + cost) {
                    dist[x[0]][stops - 1] = x[1] + cost;
                    pq.offer(new int[] { dist[x[0]][stops - 1], x[0], stops - 1 });
                }

            }

        }

        return -1;

    }
}