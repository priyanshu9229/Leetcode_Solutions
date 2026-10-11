class Solution {
    public boolean isFascinating(int n) {
        // Concatenate n, 2*n, and 3*n as strings
        String str = String.valueOf(n) + String.valueOf(n * 2) + String.valueOf(n * 3);
        
        // A fascinating number must be exactly 9 digits long (digits 1 to 9)
        if (str.length() != 9) return false;
        
        // Use a boolean array to track seen digits (indices 1 to 9)
        boolean[] seen = new boolean[10];
        
        for (int i = 0; i < str.length(); i++) {
            int digit = str.charAt(i) - '0';
            
            // If it's '0' or we have already seen this digit, it's not fascinating
            if (digit == 0 || seen[digit]) {
                return false;
            }
            
            // Mark the digit as seen
            seen[digit] = true;
        }
        
        return true;
    }
}
