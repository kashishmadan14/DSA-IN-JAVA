class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark coverage intervals of existing working bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n, i + v + 1);
                diff[left]++;
                diff[right]--;
            }
        }

        // 2. Sweep across the road; each new bulb covers up to 3 positions [j-1, j, j+1]
        int lit = 0;
        int darkLen = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            lit += diff[i];
            if (lit > 0) {
                ans += (darkLen + 2) / 3;
                darkLen = 0;
            } else {
                darkLen++;
            }
        }

        // Handle any trailing dark segment at the end of the road
        ans += (darkLen + 2) / 3;
        return ans;
    }
}
