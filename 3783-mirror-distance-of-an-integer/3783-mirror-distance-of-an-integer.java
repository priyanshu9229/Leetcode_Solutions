class Solution {
    public int mirrorDistance(int n) {
        int temp = n;
        String sum = "";
        while(n > 0) {
            int rem = n%10;
            sum += String.valueOf(rem);
            n = n / 10;
        }
        return Math.abs(temp - Integer.parseInt(sum));
    
         

        
    }
}