class Solution {
    // class Pair {
    //     int point;
    //     int cap;

    //     Pair(int point, int cap) {
    //         this.point = point;
    //         this.cap = cap;
    //     }
    // }

    public boolean carPooling(int[][] trips, int capacity) {

        // List<Pair> lst = new ArrayList<>();

        // for (int i = 0; i < trips.length; i++) {
        //     lst.add(new Pair(trips[i][1], trips[i][0]));
        //     lst.add(new Pair(trips[i][2], -1 * trips[i][0]));
        // }

        // Collections.sort(lst, (a, b) -> {
        //     if (a.point != b.point)
        //         return Integer.compare(a.point, b.point);
        //     else
        //         return Integer.compare(a.cap, b.cap);
        // });
        // int currcap = 0;
        // for (var x : lst) {
        //     currcap += x.cap;
        //     if (currcap > capacity)
        //         return false;
        // }
        // return true;

        //OPTIMISED:
        int[] diff = new int[1001];
        for (int[] t : trips) {
            diff[t[1]] += t[0];
            diff[t[2]] -= t[0];
        }

        int load = 0;
        for (int change : diff) {
            load += change;
            if (load > capacity)
                return false;
        }
        return true;
    }
}