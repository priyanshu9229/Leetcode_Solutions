class Solution {
    public int commonFactors(int a, int b) {
        int temp = Math.min(a,b);
        int count = 1;
        for(int i = 2; i < temp+1; i++) {
            if(a % i == 0 && b % i == 0) {
                count++;
            }
        }
        return count;
    }
}