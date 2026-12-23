class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        int remove = distinct - k;
        int deletions = 0;

        // Start from the first non-zero frequency
        int i = 0;
        while (i < 26 && freq[i] == 0) {
            i++;
        }

        while (remove > 0) {
            deletions += freq[i];
            i++;
            remove--;
        }

        return deletions;
    }
}