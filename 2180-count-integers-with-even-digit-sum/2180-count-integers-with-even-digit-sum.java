class Solution {
    public int countEven(int num) {
        int count = 0;
        for(int i = 2; i <= num; i++) {
            if(dgtSum(i) % 2 == 0) count++;
        }
        return count;
    }

    private int dgtSum(int num) {
        int sum = 0;
        while(num > 0) {
            int rem = num % 10;
            sum += rem;
            num /= 10;
        }
        return sum;
    }
}