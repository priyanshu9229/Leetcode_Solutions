class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int sum = 0;
        int closestSum = 100000; //assume or closestSum = nums[0] + nums[1] + nums[2]
        for(int i = 0; i <= nums.length-3; i++) {
            int l = i+1;
            int r = nums.length-1;
            while(l < r) {
                sum = nums[l] + nums[r] + nums[i];
                if(sum == target) return sum;
                if(Math.abs(target-sum) < Math.abs(target - closestSum)) {
                    closestSum = sum;
                }
                if(sum > target) r--;
                else l++;
            }
        }
        return closestSum;
    }
}