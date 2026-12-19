        class Solution {
    public int maxFreqSum(String s) {
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }
        int maxV = 0, maxC = 0;
        for (int i = 0; i < 26; i++) {
            char c = (char) ('a' + i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                if (count[i] > maxV) maxV = count[i];
            } else {
                if (count[i] > maxC) maxC = count[i];
            }
        }
        return maxV + maxC;
    }
}