class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        if(x % dgtSum(x) == 0) return dgtSum(x);
        return -1;
    }
    private int dgtSum(int n) {
        int sum = 0;
        while(n > 0) {
            int rem = n % 10;
            sum += rem;
            n /= 10;
        }
        return sum;
    }
}