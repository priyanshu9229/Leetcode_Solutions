class Solution {
    public long putMarbles(int[] weights, int k) {
        int n = weights.length;
        int m = n - 1;

        int pairSum[] = new int[m];

        for(int i = 0; i < n-1; i++) {
            pairSum[i] = weights[i] + weights[i+1];
        }
        Arrays.sort(pairSum);

        long maxSum = 0;
        long minSum = 0;

        for(int i = 0; i < k - 1; i++) {
            minSum += pairSum[i];
            maxSum += pairSum[m-1-i];

        }
        return maxSum - minSum;
    }
}