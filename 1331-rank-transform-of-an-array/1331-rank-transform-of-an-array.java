import java.util.Arrays;
import java.util.HashMap;

class Solution {
    public int[] arrayRankTransform(int[] arr) {
        // 1. Create a copy and sort it to find the numerical order
        int[] sortedArr = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sortedArr);
        
        // 2. Map each unique number to its rank
        HashMap<Integer, Integer> numToRank = new HashMap<>();
        int rank = 1;
        
        for (int num : sortedArr) {
            // Only assign a rank if we haven't seen this number yet
            if (!numToRank.containsKey(num)) {
                numToRank.put(num, rank);
                rank++; // Increment rank only for unique numbers
            }
        }
        
        // 3. Replace the original elements with their ranks
        for (int i = 0; i < arr.length; i++) {
            arr[i] = numToRank.get(arr[i]);
        }
        
        return arr;
    }
}
