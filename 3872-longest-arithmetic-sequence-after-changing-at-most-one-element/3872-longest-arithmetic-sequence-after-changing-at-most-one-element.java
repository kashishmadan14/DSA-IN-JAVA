class Solution {
    public int longestArithmetic(int[] values) {
        int len = values.length;
        int[] prefixRun = new int[len];
        int[] suffixRun = new int[len];
        
        prefixRun[0] = 1;
        prefixRun[1] = 2;
        int best = 2;
        for (int idx = 2; idx < len; idx++) {
            prefixRun[idx] = (values[idx] - values[idx - 1] == values[idx - 1] - values[idx - 2]) 
                             ? prefixRun[idx - 1] + 1 : 2;
            best = Math.max(best, prefixRun[idx]);
        }
        
        suffixRun[len - 1] = 1;
        suffixRun[len - 2] = 2;
        for (int idx = len - 3; idx >= 0; idx--) {
            suffixRun[idx] = (values[idx + 1] - values[idx] == values[idx + 2] - values[idx + 1]) 
                             ? suffixRun[idx + 1] + 1 : 2;
        }
        
        best = Math.max(best, Math.max(suffixRun[1] + 1, prefixRun[len - 2] + 1));
        
        for (int idx = 1; idx < len - 1; idx++) {
            best = Math.max(best, Math.max(prefixRun[idx - 1] + 1, suffixRun[idx + 1] + 1));
            int span = values[idx + 1] - values[idx - 1];
            if (span % 2 == 0) {
                int step = span / 2;
                int leftPart = (idx >= 2 && values[idx - 1] - values[idx - 2] == step) ? prefixRun[idx - 1] : 1;
                int rightPart = (idx <= len - 3 && values[idx + 2] - values[idx + 1] == step) ? suffixRun[idx + 1] : 1;
                best = Math.max(best, leftPart + 1 + rightPart);
            }
        }
        return best;
    }
}
