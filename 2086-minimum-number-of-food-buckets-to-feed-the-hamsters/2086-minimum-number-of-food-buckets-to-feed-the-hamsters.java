class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Already fed by a bucket on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                // Prefer placing on the right to possibly feed the next hamster too
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } else if (i > 0 && arr[i - 1] == '.') {
                    // Fallback to placing on the left
                    arr[i - 1] = 'B';
                    buckets++;
                } else {
                    // Surrounded by hamsters or edges with no empty spot
                    return -1;
                }
            }
        }

        return buckets;
    }
}
