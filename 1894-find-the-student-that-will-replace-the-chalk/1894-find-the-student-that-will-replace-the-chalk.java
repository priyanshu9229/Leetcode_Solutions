class Solution {
    public int chalkReplacer(int[] chalk, int k) {
        int ans = 0;
        while(k >= 0) {
            for(int i = 0; i < chalk.length; i++) {
               k =  k - chalk[i];
               ans = i;
               if(k < 0) break;
            }
        }
        return ans;
        
        
    }
}