

public class Solution {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        boolean[] state = new boolean[101];  // 1 to 100 bulbs
        
        
        for (int num : bulbs) {
            state[num] = !state[num]; 
        }
        
        List<Integer> result = new ArrayList<>();
        
        // Check which bulbs are ON
        for (int i = 1; i <= 100; i++) {
            if (state[i]) {
                result.add(i);
            }
        }
        
        return result;
    }
}