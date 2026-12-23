class Solution {
    public int maximumSum(int[] arr) {

        // int mini = 0, ans = Integer.MIN_VALUE, sum = arr[0];
        // PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        // int n = arr.length;
        // if (n == 1)
        //     return arr[0];
        // for (int i = 1; i < n; i++) {

        //     if (arr[i] < 0 && pq.size() < 1) {
        //         pq.offer(arr[i]);
        //         continue;
        //     } else if (arr[i] < 0) {

        //         pq.offer(arr[i]);
        //         if (pq.peek() + sum > 0) {
        //             sum += pq.peek();
        //             pq.poll();
        //             // pq.clear();

        //         } else {
        //             pq.clear();
        //             if (arr[i] > 0) {

        //                 sum = arr[i];
        //                 //  pq.clear();
        //             } else {
        //                 pq.offer(arr[i]);
        //                 // sum=arr[i];
        //             }
        //             // pq.clear();
        //         }
        //     } else
        //         sum += arr[i];
        //     System.out.println(sum);
        //     ans = Math.max(sum, Math.max(ans, arr[i]));
        // }

        // return ans;

         int mini = 0, ans = arr[0], sum = arr[0];     
        int n = arr.length;                          
        if (n == 1)
            return arr[0];
        for (int i = 1; i < n; i++) {
            mini = Math.max(sum, mini + arr[i]);      
            sum = Math.max(sum + arr[i], arr[i]);     
            ans = Math.max(ans, Math.max(sum, mini));
        }

        return ans;
    }
}