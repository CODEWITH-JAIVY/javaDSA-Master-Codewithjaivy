class Solution {

    public static String getSmallestBaseSegment(int segmentSize, String missingData) {

        int[] freq = new int[26];

        for (char ch : missingData.toCharArray()) {
            freq[ch - 'a']++;
        }

        int low = 1;
        int high = missingData.length();

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (canBuild(mid, segmentSize, freq)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        if (!canBuild(low, segmentSize, freq))
            return "-1";

        int[] base = new int[26];
        int used = 0;

        for (int i = 0; i < 26; i++) {

            if (freq[i] == 0)
                continue;

            base[i] = (freq[i] + low - 1) / low;
            used += base[i];
        }

        base[0] += segmentSize - used;

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < 26; i++) {

            while (base[i]-- > 0)
                ans.append((char) ('a' + i));
        }

        return ans.toString();
    }

    private static boolean canBuild(int copies, int segmentSize, int[] freq) {

        long required = 0;

        for (int f : freq) {

            if (f == 0)
                continue;

            required += (f + copies - 1) / copies;

            if (required > segmentSize)
                return false;
        }

        return true;
    }
}