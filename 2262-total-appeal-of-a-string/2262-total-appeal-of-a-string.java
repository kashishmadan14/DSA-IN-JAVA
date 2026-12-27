import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        long totalAppeal = 0;
        long currentAppeal = 0;
        
        // Stores the last seen index for each character ('a' to 'z')
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        
        for (int i = 0; i < s.length(); i++) {
            int charIndex = s.charAt(i) - 'a';
            
            // Number of substrings ending at 'i' where s.charAt(i) is a new distinct character
            currentAppeal += i - lastSeen[charIndex];
            
            // Add the appeal of all substrings ending at index 'i' to the total
            totalAppeal += currentAppeal;
            
            // Update the last seen position of the current character
            lastSeen[charIndex] = i;
        }
        
        return totalAppeal;
    }
}
