
class Solution {
    public int minOperations(int[] nums) {
        Map<Integer, Integer> parent = new HashMap<>();

        int ans = 0;
        int n = nums.length;

        for (int i = 0; i < n / 2; i++) {
            int a = nums[i];
            int b = nums[n - 1 - i];

            if (a == b) continue;

            int pa = find(parent, a);
            int pb = find(parent, b);

            if (pa != pb) {
                parent.put(pa, pb);
                ans++;
            }
        }

        return ans;
    }

    private int find(Map<Integer, Integer> parent, int x) {
        if (!parent.containsKey(x)) {
            parent.put(x, x);
        }

        if (parent.get(x) != x) {
            parent.put(x, find(parent, parent.get(x)));
        }

        return parent.get(x);
    }
}
