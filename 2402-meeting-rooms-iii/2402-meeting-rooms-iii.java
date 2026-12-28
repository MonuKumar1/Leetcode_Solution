import java.util.*;

class Solution {
    class Pair {
        long eT;   // long: delayed end times can overflow int
        int ind;   

        public Pair(long eT, int ind) {
            this.eT = eT;
            this.ind = ind;
        }
    }

    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> fRoom = new PriorityQueue<>();
        PriorityQueue<Pair> endT = new PriorityQueue<>((a, b) -> {
            if (a.eT != b.eT) return Long.compare(a.eT, b.eT);
            return Integer.compare(a.ind, b.ind);
        });

        for (int i = 0; i < n; i++) {
            fRoom.offer(i);
        }

        int[] ans = new int[n];

        for (int[] m : meetings) {
            // free every room that has finished by this start time
            while (!endT.isEmpty() && endT.peek().eT <= m[0]) {
                fRoom.offer(endT.poll().ind);
            }

            int room;
            long end = m[1];

            if (!fRoom.isEmpty()) {
                room = fRoom.poll();
            } else {
                // wait for the earliest room, keeping the same duration
                Pair p = endT.poll();
                room = p.ind;
                end = p.eT + (m[1] - m[0]);
            }

            ans[room]++;
            endT.offer(new Pair(end, room));
        }

        int res = 0;
        for (int i = 1; i < n; i++) {
            if (ans[i] > ans[res]) res = i;
        }
        return res;
    }
}