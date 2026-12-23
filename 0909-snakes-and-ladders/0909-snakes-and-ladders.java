class Solution {

    int[][] matrixFun(int ns) {
        int res[][] = new int[ns][ns];

        int i = 0, j = 0;
        boolean flag =  ns % 2 == 0;         
        int cnt = ns * ns;
        while (i < ns) {
            if (flag) {
                for (int k = 0; k < ns; k++) {
                    res[i][k] = cnt;
                    cnt--;
                }
                flag = false;
            } else {
                for (int k = ns - 1; k >= 0; k--) {
                    res[i][k] = cnt;
                    cnt--;
                }
                flag = true;
            }
            i++;
        }
        return res;
    }

    public int snakesAndLadders(int[][] board) {
        int ns = board.length;
        Deque<int[]> q = new ArrayDeque<>();
        q.addLast(new int[]{ns - 1, 0});
        int n = ns * ns;
        boolean vis[] = new boolean[n + 1];    
        vis[1] = true;                        
        int[][] matrix = matrixFun(ns);

        int[][] pos = new int[n + 1][];        
        for (int r = 0; r < ns; r++)
            for (int col = 0; col < ns; col++)
                pos[matrix[r][col]] = new int[]{r, col};

        int moves = 0;                        

        while (q.size() > 0) {
            moves++;                         
            for (int size = q.size(); size > 0; size--) { 
                int[] c = q.pollFirst();
                int xc = c[0], yc = c[1];
                int x = matrix[xc][yc];

                for (int i = x + 1; i <= Math.min(x + 6, n); i++) {
                    int r = pos[i][0], col = pos[i][1];   
                    int next = board[r][col] == -1 ? i : board[r][col];

                    if (next == n) return moves;
                    if (!vis[next]) {
                        vis[next] = true;
                        q.addLast(pos[next]);
                    }
                }
            }
        }
        return -1;                             
    }
}