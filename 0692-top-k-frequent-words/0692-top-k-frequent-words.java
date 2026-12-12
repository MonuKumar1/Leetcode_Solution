class Solution {
    class Pair{
        String str;
        int cnt;
        Pair(String str,int cnt){
            this.str = str;
            this.cnt = cnt;
        }
    }
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer>mp = new HashMap<>();
        for(var x:words){
            mp.putIfAbsent(x,0);
            mp.merge(x,1,Integer::sum);
        }
        PriorityQueue<Pair>pq = new PriorityQueue<>((a,b)->{
            if(a.cnt==b.cnt) return b.str.compareTo(a.str);// lex decreasing
            else return Integer.compare(a.cnt,b.cnt); // ascending
        });

        for(var it:mp.entrySet()){
            pq.offer(new Pair(it.getKey(),it.getValue()));
            if(pq.size()>k)pq.poll();
        }

        List<String> ans = new ArrayList<>();

        while(pq.size()>0){
            ans.add(pq.peek().str);
            System.out.println(pq.peek().cnt);
            pq.poll();
        }
        Collections.reverse(ans);
        return ans;
    }
}