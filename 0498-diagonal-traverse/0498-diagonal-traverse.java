import java.util.*;

class Solution {
    public int[] findDiagonalOrder(int[][] mat) {      
        int m = mat.length;
        int n = mat[0].length;
        int[] result = new int[m * n];
        
        // Group elements by diagonal index sum (i + j)
        Map<Integer, ArrayList<Integer>> mp = new HashMap<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int key = i + j;
                if (!mp.containsKey(key)) {
                    mp.put(key, new ArrayList<>());
                }
                mp.get(key).add(mat[i][j]);
            }
        }
        
        int idx = 0;
        int totalDiagonals = m + n - 1; // Total number of diagonals
        
        // Reconstruct the sequential output array
        for (int key = 0; key < totalDiagonals; key++) {
            ArrayList<Integer> diagonal = mp.get(key);
            
            if (key % 2 == 0) {
                Collections.reverse(diagonal);
            }
            
            for (int num : diagonal) {
                result[idx] = num;
                idx++;
            }
        }
        
        return result;
    }
}
