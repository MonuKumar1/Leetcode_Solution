class Solution {
    boolean vis[];

    boolean solve(int[] mat, int ind, int tar, int k, int cursum) {
        if (k == 0)
            return true;

        if (cursum == tar)
            return solve(mat, 0, tar, k - 1, 0);
        if (ind >= mat.length) {
            return false;
        }

        for (int i = ind; i < mat.length; i++) {

            if (vis[i] || cursum + mat[i] > tar)
                continue;

            vis[i] = true;
            if (solve(mat, i + 1, tar, k, cursum + mat[i]))
                return true;
            vis[i] = false;
        }
        return false;

    }

    public boolean makesquare(int[] mat) {

        int sum = Arrays.stream(mat).sum();
        if (sum % 4 != 0)
            return false;
        int tsum = sum / 4;
        int n = mat.length;

        vis = new boolean[n];
        mat = Arrays.stream(mat).sorted().toArray();
        return solve(mat, 0, tsum, 4, 0);

    }
}