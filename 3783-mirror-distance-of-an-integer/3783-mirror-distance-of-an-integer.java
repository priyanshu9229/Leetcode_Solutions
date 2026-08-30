class Solution {
    public int mirrorDistance(int n) {
        int temp = n;
        String sum = "";
        while(n > 0) {
            int rem = n%10;
            sum += String.valueOf(rem);
            n = n / 10;
        }
        int num2 = Integer.parseInt(sum);
        int ans = Math.abs(temp - num2);
        return ans;
         

        
    }
}