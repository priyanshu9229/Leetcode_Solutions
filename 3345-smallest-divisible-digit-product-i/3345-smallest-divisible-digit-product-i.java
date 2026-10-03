class Solution {
    public int smallestNumber(int n, int t) {
        while(digitProduct(n) % t != 0) {
            n++;
        }
        return n;
    }

    private int digitProduct(int n) {
        int pro = 1;
        while(n > 0) {
            int rem = n % 10;
            pro *= rem;
            n /= 10;
        }
        return pro;
    }
}