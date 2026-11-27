class Solution {
    public String frequencySort(String s) {
        // 1. Count frequencies using a fixed ASCII array
        int[] freq = new int[128];
        for (char c : s.toCharArray()) {
            freq[c]++;
        }

        // 2. Group characters into frequency buckets
        List<Character>[] buckets = new List[s.length() + 1];
        for (int i = 0; i < 128; i++) {
            if (freq[i] > 0) {
                if (buckets[freq[i]] == null) {
                    buckets[freq[i]] = new ArrayList<>();
                }
                buckets[freq[i]].add((char) i);
            }
        }

        // 3. Build result from highest frequency down to 1
        StringBuilder sb = new StringBuilder(s.length());
        for (int count = s.length(); count > 0; count--) {
            if (buckets[count] != null) {
                for (char c : buckets[count]) {
                    sb.append(String.valueOf(c).repeat(count));
                }
            }
        }

        return sb.toString();
    }
}