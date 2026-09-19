class Solution {
    public int maxCoins(int[] piles) {
        int n = piles.length;
        int ans = 0;
        Arrays.sort(piles);
        int l = 0;
        int r = n-1;
        while(r-l >= 2) {
            ans += piles[r-1];
            l++;
            r = r - 2;
        }
        
        return ans;

        
    }
}