class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        long minAvg = Long.MAX_VALUE;
        int ans = 0;

        for(int i = 0; i < n; i++) {
            sum += nums[i];
        }
        long leftSum = 0;
        long rightSum = 0;

        for(int j = 0; j < n; j++) {
            leftSum += nums[j];
            rightSum = sum - leftSum;

            long avg1 = leftSum / (j+1);
            long avg2 = 0;
            if(j == n - 1) avg2 = 0;
            else  avg2 = rightSum / (n - j - 1);
            long avg = Math.abs(avg1-avg2);

            if(avg < minAvg) {
                ans = j;
                minAvg = avg;
            }
        }
        return ans;

    }
}