class Solution {

    public void rotate(int[][] m) {
        int n = m.length;

        for(int j=0;j<n;j++){

            int l = 0, h=n-1;

            while(l<h){
                int temp = m[l][j];
                m[l][j] = m[h][j];
                m[h][j] = temp;
                l++;h--;

            }
            
        }




        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                int temp = m[i][j];
                m[i][j] = m[j][i];
                m[j][i] = temp;
            }
        }
      
    }
}
