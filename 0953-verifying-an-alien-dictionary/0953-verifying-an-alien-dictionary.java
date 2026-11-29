class Solution {
    public boolean isAlienSorted(String[] words, String order) {

        int arr[] = new int[26];
        for (int i = 0; i < 26; i++) {
            arr[order.charAt(i) - 'a'] = i;
        }
        int n = words.length;

        for (int i = 0; i < n-1; i++) {
            int m = words[i].length();
            for (int j = 0; j < m; j++) {

                if (j >= words[i + 1].length())
                    return false;

                if (words[i].charAt(j) != words[i + 1].charAt(j)) {
                    int currentWordChar = words[i].charAt(j) - 'a';
                    int nextWordChar = words[i + 1].charAt(j) - 'a';
                    if (arr[currentWordChar] > arr[nextWordChar])
                        return false;
                    else
                        break;
                }
            }
        }
        return true;
    }
}