import java.util.Arrays;

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        int maxLen = 1;

        // 1. Longest non-decreasing subarray ending at index i
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                left[i] = left[i - 1] + 1;
            }
            maxLen = Math.max(maxLen, left[i]);
        }

        // 2. Longest non-decreasing subarray starting at index i
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // 3. Try replacing each element nums[i]
        for (int i = 0; i < n; i++) {
            int leftRun = (i > 0) ? left[i - 1] : 0;
            int rightRun = (i < n - 1) ? right[i + 1] : 0;

            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                // nums[i] can bridge the left and right runs
                maxLen = Math.max(maxLen, leftRun + 1 + rightRun);
            } else {
                // Extend either the left run or the right run by 1
                maxLen = Math.max(maxLen, Math.max(leftRun, rightRun) + 1);
            }
        }

        return maxLen;
    }
}
