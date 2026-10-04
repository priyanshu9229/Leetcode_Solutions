class Solution {
    public boolean checkValidString(String s) {
        int low = 0;  // Min open parentheses possible
        int high = 0; // Max open parentheses possible
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (c == '(') {
                low++;
                high++;
            } else if (c == ')') {
                low = Math.max(0, low - 1);
                high--;
            } else { // c == '*'
                low = Math.max(0, low - 1); // Treat * as ')'
                high++;                     // Treat * as '('
            }
            
            if (high < 0) {
                return false; // Too many closing parentheses
            }
        }
        
        return low == 0; // All open parentheses must be matchable
    }
}
