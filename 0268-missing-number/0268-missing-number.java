// class Solution {
//     public int missingNumber(int[] nums) {
//         Arrays.sort(nums);
//         int sum1 = 0;
//         int sum2 = 0;
//         for(int i = 0; i <= nums.length; i++) {
//             sum1 += i;
            
//         }
//         for(int j = 0; j < nums.length; j++) {
//             sum2 += nums[j];
//         }
//         return sum1-sum2;
        
//     }
// }


import java.util.Arrays;

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        
        // Calculate expected sum using Gauss' formula: n * (n + 1) / 2
        int expectedSum = n * (n + 1) / 2;
        
        // Calculate the actual sum of the array
        int actualSum = 0;
        for (int i = 0; i < n; i++) {
            actualSum += nums[i];
        }
        
        // The difference is the missing number
        return expectedSum - actualSum;
    }
}
