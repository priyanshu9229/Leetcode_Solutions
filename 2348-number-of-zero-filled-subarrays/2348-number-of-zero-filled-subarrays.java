// class Solution {
//     public long zeroFilledSubarray(int[] nums) {
//         long res = 0;

//         int n = nums.length;

//         int i = 0;

//         while(i < n) {
//            long l = 0;

//             if(nums[i] == 0) {
//                 while(i < n && nums[i] == 0) {
//                     i++;
//                     l++;
//                 }
//             }
//             else i++;

//             res += (l)*(l+1)/2;
//         }
//         return res;
//     }
// }

//approach 2

class Solution {
    public long zeroFilledSubarray(int[] nums) {
        int n = nums.length;

        long result = 0;
        int count = 0;

        for(int i = 0; i < n; i++){
            if(nums[i] == 0) count++;
            else count = 0;
            result = result + count;
        }
        return result;  
    }
}