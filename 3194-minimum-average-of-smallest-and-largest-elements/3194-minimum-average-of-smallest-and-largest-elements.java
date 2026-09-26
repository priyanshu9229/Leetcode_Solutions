class Solution {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        double ans[] = new double[nums.length/2];
        int i = 0;
        while(i < nums.length/2) {
            ans[i] = (nums[i] + nums[nums.length-1-i])/2.0;
            i++;
        }
        Arrays.sort(ans);
        return ans[0];
        
    }
}