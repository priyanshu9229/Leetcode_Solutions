class Solution {
    public long countCommas(long n) {
        long ans = 0;
        long lower = 1000;
        int commas = 1;
        
        while (lower<=n) {
            long upper = lower * 1000 - 1;
            if (upper > n) upper=n;
            
            ans += (upper-lower+1)*commas;
            
            lower *= 1000;
            commas++;
        }
        return ans;
    }
}