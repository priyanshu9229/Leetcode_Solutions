class Solution {
    public long sumAndMultiply(int n) {
        if(n == 0) return 0; 
        String str = String.valueOf(n);
        String ans = "";
        int sum = 0;
        for(int i = 0; i < str.length(); i++) {
            sum += (str.charAt(i) - '0');
            if(str.charAt(i) > '0') ans += str.charAt(i);
        }
        int res = Integer.parseInt(ans);
        return 1L*res*sum;
    }
}