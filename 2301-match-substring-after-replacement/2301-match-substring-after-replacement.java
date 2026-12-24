class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // 1. Build a directed ASCII lookup table for valid replacements
        boolean[][] canReplace = new boolean[128][128];
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // 2. Slide a window of size m across string s
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;

            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);

                // Check if characters already match OR if subChar can turn into sChar
                if (subChar != sChar && !canReplace[subChar][sChar]) {
                    isMatch = false;
                    break;
                }
            }

            if (isMatch) {
                return true;
            }
        }

        return false;
    }
}
