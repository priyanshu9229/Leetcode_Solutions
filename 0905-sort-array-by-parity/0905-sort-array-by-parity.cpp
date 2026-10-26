// class Solution {
// public:
//     vector<int> sortArrayByParity(vector<int>& nums) {
//         vector<int> res;
//         for(int i = 0; i < nums.size(); i++) {
//             if(nums[i] % 2 == 0) res.push_back(nums[i]);
//         }
//         for(int i = 0; i < nums.size(); i++) {
//             if(nums[i] % 2 != 0) res.push_back(nums[i]);
//         }
//         return res;
        
//     }
// };            //solve by myself


//Approach-1 (Using simple iteration)
//T.C : O(n)
class Solution {
public:
    vector<int> sortArrayByParity(vector<int>& nums) {
        int j = 0;
        
        for(int i = 0; i<nums.size(); i++) {
            
            if(nums[i]%2 == 0) {//even
                swap(nums[i], nums[j]);
                j++;
            }
        }
        
        return nums;
    }
};


