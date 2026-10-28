// class Solution {
// public:
//     int minOperations(vector<int>& nums) {
//         int n = nums.size();
//         int result = INT_MAX;

//         for(int i = 0; i < n; i++) {
//             int L = nums[i];
//             int R = L + n - 1;

//             unordered_set<int> used;
//             int operations = 0;
//             for(int j = 0; j < n; j++) {
//                 if(nums[j] >= L && nums[j] <= R && used.find(nums[j]) == used.end()) {
//                     used.insert(nums[j]);
//                     continue;
//                 }
//                 else operations++;
//             }
//             result = min(result,operations);
//         }
//         return result;
//     }
// };                  //TLE


//optimized

class Solution {
public:
    int minOperations(vector<int>& nums) {
        int n = nums.size();
        sort(nums.begin(), nums.end());
        nums.erase(unique(nums.begin(), nums.end()), nums.end());
        
        int maxUnique = 0;
        int j = 0;
 
        for (int i = 0; i < nums.size(); i++) {
            while (j < nums.size() && nums[j] <= nums[i] + n - 1) {
                j++;
            }
            maxUnique = max(maxUnique, j - i);
        }
        
        
        return n - maxUnique;
    }
};
