class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        
        // Digits only appear at odd indices (1, 3, 5, ...)
        for (int i = 1; i < chars.length; i += 2) {
            // Convert digit char to int (chars[i] - '0') and add to the previous letter
            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
        }
        
        return String.valueOf(chars);
    }
}
