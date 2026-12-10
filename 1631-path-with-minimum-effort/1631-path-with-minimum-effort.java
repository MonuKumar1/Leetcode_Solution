
class Solution {

    int[][] dirs = { { 1, 0 }, { -1, 0 }, { 0, -1 }, { 0, 1 }};

    int solve(int[][] h, int i, int j, int currentEffort, int[][] best) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        best[i][j] = currentEffort;

        pq.offer(new int[] { currentEffort, i, j });

        int r = h.length;
        int c = h[0].length;

        while (pq.size() > 0) {

            int[] node = pq.poll();

            i = node[1];
            j = node[2];
            currentEffort = node[0];

            if (currentEffort > best[i][j]) {
                continue;
            }
            if (i == r - 1 && j == c - 1) {
                return currentEffort;
            }

            for (int[] d : dirs) {

                int x = i + d[0];
                int y = j + d[1];

                if (x < 0 || x >= r || y < 0 || y >= c) {
                    continue;
                }

                int nextEffort = Math.max(currentEffort,Math.abs(h[i][j] - h[x][y]));

                if (nextEffort < best[x][y]) {
                    best[x][y] = nextEffort;
                    pq.offer(new int[] { nextEffort, x, y });
                }
            }

        }

        return  0;
    }

    public int minimumEffortPath(int[][] h) {

        int r = h.length;
        int c = h[0].length;

        int[][] best = new int[r][c];

        for (int[] row : best) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        return solve(h, 0, 0, 0, best);

        // return best[r - 1][c - 1];
    }
}
