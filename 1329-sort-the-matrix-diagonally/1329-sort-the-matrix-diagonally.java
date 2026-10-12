class Solution {
    public int[][] diagonalSort(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        Map<Integer, ArrayList<Integer>> mp = new HashMap<>();

        // 1. Store diagonal elements
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
               int key = i - j;
                
                // If the key doesn't exist, create an empty list first
                if (!mp.containsKey(key)) {
                    mp.put(key, new ArrayList<>());
                }
                
                // Fetch the list for this key and add the current element
                mp.get(key).add(mat[i][j]);
            }
        }

        // 2. Sort them
        for (ArrayList<Integer> diagonal : mp.values()) {
            Collections.sort(diagonal);
        }

        // 3. Put them back in sorted fashion (Back to Front)
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                ArrayList<Integer> list = mp.get(i - j);
                // list.remove(list.size() - 1) works exactly like pop_back()
                mat[i][j] = list.remove(list.size() - 1);
            }
        }

        return mat;
    }
}