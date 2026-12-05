class Solution {
    public int ladderLength(String sw, String ew, List<String> lst) {

        Map<String, List<String>> mp = new HashMap<>();
        // 
        if (!lst.contains(ew))
            return 0;

        Set<String>lstset = new HashSet<>(lst);
        lst.add(sw);
        int n = lst.size();
        for (int i = 0; i < n; i++) {

            String word = lst.get(i);
            if (mp.get(word) == null)
                mp.put(word, new ArrayList<>());

            for (int k = 0; k < word.length(); k++) {

                for (int p = 0; p < 26; p++) {
                    StringBuilder temp1 = new StringBuilder(word);

                    temp1.setCharAt(k, (char) ('a' + p));
                    String temp = temp1.toString();

                    if (lstset.contains(temp)) {
                        if (mp.get(temp) == null)
                            mp.put(temp, new ArrayList<>());

                        // mp.get(temp).add(word);
                        mp.get(word).add(temp);

                    }
                }
            }
        }

        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        q.offer(sw);
        visited.add(sw);

        int count = 1;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                String node = q.poll();

                for (String it : mp.get(node)) {

                    if (it.equals(ew)) {
                        return count + 1;
                    }

                    if (visited.add(it)) {
                        q.offer(it);
                    }
                }
            }

            count++;
        }

        return 0;

    }
}