import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // Maps the value to its most recent index
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                // If a duplicate is found within distance k, return true
                if (i - map.get(nums[i]) <= k) {
                    return true;
                }
            }
            // Always update the map with the latest index
            map.put(nums[i], i);
        }
        return false;
    }
}
