class Solution {
    public int maximizeSum(int[] nums, int k) {
        Arrays.sort(nums);
        int sum = nums[nums.length-1];
        int ans = 0;
        while(k > 0){
            ans += sum;
            sum++;
            k--;
        }
        return ans;
    }
}

// class Solution {
//     public int maximizeSum(int[] nums, int k) {
//         int maxNum = 0;
        
//         // Find the maximum element in O(N) time
//         for (int num : nums) {
//             maxNum = Math.max(maxNum, num);
//         }
        
//         // Calculate the arithmetic progression sum directly
//         return maxNum * k + (k * (k - 1)) / 2;
//     }
// }
