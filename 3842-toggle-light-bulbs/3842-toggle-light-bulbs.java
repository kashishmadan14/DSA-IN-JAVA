import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] state = new int[101]; // 0 = off, 1 = on
        List<Integer> result = new ArrayList<>();

        for (int b : bulbs) {
            state[b] ^= 1; // toggle between 0 and 1
        }

        for (int i = 1; i <= 100; i++) {
            if (state[i] == 1) {
                result.add(i); // already in ascending order
            }
        }

        return result;
    }
}
