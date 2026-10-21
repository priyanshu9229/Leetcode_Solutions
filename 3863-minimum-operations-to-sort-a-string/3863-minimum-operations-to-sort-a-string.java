class Solution {
    public int minOperations(String s) {
        int n = s.length();
        
        // Case 1: Already sorted
        boolean isSorted = true;
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) < s.charAt(i - 1)) {
                isSorted = false;
                break;
            }
        }
        if (isSorted) return 0;
        
        // Case 2: Length is 2 and unsorted -> Impossible
        if (n == 2) return -1;
        
        // Find the global minimum and maximum characters
        char minChar = s.charAt(0);
        char maxChar = s.charAt(0);
        for (int i = 1; i < n; i++) {
            char c = s.charAt(i);
            if (c < minChar) minChar = c;
            if (c > maxChar) maxChar = c;
        }
        
        // Case 3: Min at start OR Max at end -> 1 operation
        if (s.charAt(0) == minChar || s.charAt(n - 1) == maxChar) {
            return 1;
        }
        
        // Case 4: Min is at the middle somewhere OR Max is at the middle somewhere -> 2 operations
        for (int i = 1; i < n - 1; i++) {
            if (s.charAt(i) == minChar || s.charAt(i) == maxChar) {
                return 2;
            }
        }
        
        // Case 5: Max is at index 0 AND Min is at index n-1 -> 3 operations
        return 3;
    }
}
