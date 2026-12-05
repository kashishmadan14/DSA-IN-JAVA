class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            int len = stack.length();
            if (len > 0 && isConsecutive(stack.charAt(len - 1), c)) {
                stack.deleteCharAt(len - 1); // Pop the top character
            } else {
                stack.append(c); // Push the current character
            }
        }
        
        return stack.toString();
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        // Consecutive if adjacent in alphabet (diff == 1) 
        // or circularly adjacent 'a' and 'z' (diff == 25)
        return diff == 1 || diff == 25;
    }
}
