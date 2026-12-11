class Solution {
    class Pair {
        int et, pt, ind;

        public Pair(int et, int pt, int ind) {
            this.et = et;
            this.pt = pt;
            this.ind = ind;
        }
    }

    public int[] getOrder(int[][] tasks) {

        int n = tasks.length;

        int[][] arr = new int[n][3];

        for(int j = 0; j < n; j++) {
            arr[j][0] = tasks[j][0];
            arr[j][1] = tasks[j][1];
            arr[j][2] = j;
        }

        Arrays.sort(arr, (a, b) -> {
            return Integer.compare(a[0], b[0]);
        });

        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> {
            if (a.pt == b.pt)
                return Integer.compare(a.ind, b.ind);
            return Integer.compare(a.pt, b.pt);
        });

        int[] ans = new int[n];

        long curr_time = 0;
        int i = 0, k = 0;

        while (i < n || !pq.isEmpty()) {

            if (pq.isEmpty() && curr_time < arr[i][0]) {
                curr_time = arr[i][0];
            }

            while (i < n && curr_time >= arr[i][0]) {
                pq.offer(new Pair(arr[i][0], arr[i][1], arr[i][2]));
                i++;
            }

            Pair p = pq.poll();

            ans[k++] = p.ind;

            curr_time += p.pt;
        }

        return ans;
    }
}