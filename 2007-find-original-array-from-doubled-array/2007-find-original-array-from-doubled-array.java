import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] findOriginalArray(int[] changed) {
        int n = changed.length;
        
        if (n % 2 != 0) {
            return new int[0];
        }
        
        Arrays.sort(changed);
        
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : changed) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        
        int[] ans = new int[n / 2];
        int index = 0;
        
        for (int num : changed) {
            if (freqMap.get(num) == 0) {
                continue;        //skip
            }
            
            int doubledValue = num * 2;

            if (freqMap.getOrDefault(doubledValue, 0) == 0) {
                return new int[0]; 
            }
            if (num == 0 && freqMap.get(0) < 2) {
                return new int[0];
            }
        
            ans[index] = num;
            index = index + 1;
            
            freqMap.put(num, freqMap.get(num) - 1);
            freqMap.put(doubledValue, freqMap.get(doubledValue) - 1);
        }
        
        return ans;
    }
}
