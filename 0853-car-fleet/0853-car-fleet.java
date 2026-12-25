class Solution {
    class Pair {
        int pos;
        int speed;

        Pair(int pos, int speed) {
            this.pos = pos;
            this.speed = speed;
        }
    }

    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        List<Pair> lst = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            lst.add(new Pair(position[i], speed[i]));
        }

        lst.sort((a, b) -> Integer.compare(a.pos, b.pos));

        Deque<Double> st = new ArrayDeque<>(); 

        for (Pair car : lst) {
            double time = (double) (target - car.pos) / car.speed;

            while (!st.isEmpty() && st.peek() <= time) {
                st.pop();
            }

            st.push(time);
        }

        return st.size();
    }
}