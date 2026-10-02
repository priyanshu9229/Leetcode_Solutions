class Solution {
    public int sumBase(int n, int k) {
        int sum = 0;
        while(n >= k) {
            int quot = n / k;
            sum += n % k;
            n = quot;
        }
    return sum + n;  
    }
}