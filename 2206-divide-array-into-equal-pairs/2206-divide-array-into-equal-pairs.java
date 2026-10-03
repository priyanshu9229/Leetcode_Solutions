class Solution {
    public boolean divideArray(int[] nums) {
        Arrays.sort(nums);
        for(int i = 0; i < nums.length-1; i = i + 2) {
            if(nums[i] != nums[i+1]) return false;
        }
        return true;
    }
}


// one more intersting way

// class Solution {
//     public boolean divideArray(int[] nums) {
//         if(nums.length % 2 != 0) return false;
//         int[] freq = new int[501];
//         for(int i = 0;i<nums.length;i++){
//             freq[nums[i]]++;
//         }
//         for(int i = 0;i<501;i++){
//             if(freq[i] % 2 != 0){
//                 return false;
//             }
//         }
//         return true;

//     }
// }
