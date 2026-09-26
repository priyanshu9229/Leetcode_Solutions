import java.util.Arrays;

class Solution {
    public int distinctAverages(int[] nums) {
        Arrays.sort(nums);
        
        int n = nums.length;
        double[] avgs = new double[n / 2];
        
        for (int i = 0; i < n / 2; i++) {
            avgs[i] = (nums[i] + nums[n - 1 - i]) / 2.0;
        }
        
        Arrays.sort(avgs);
        
        double prevAvg = -1.0; 
        int count = 0;
        
        for (int i = 0; i < avgs.length; i++) {
            if (avgs[i] != prevAvg) {
                count++;
                prevAvg = avgs[i];
            }
        }
        
        return count;
    }
}
