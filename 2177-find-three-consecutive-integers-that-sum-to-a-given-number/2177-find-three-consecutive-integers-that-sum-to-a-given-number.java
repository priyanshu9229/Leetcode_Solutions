class Solution {
    public long[] sumOfThree(long num) {
        if(num % 3 != 0) return new long[0];
        long ans[] = new long[3];
        long temp = (num - 3) / 3;
        for(int i = 0; i < 3; i++) {
            ans[i] = temp + i;
        }
        return ans;
    }
}