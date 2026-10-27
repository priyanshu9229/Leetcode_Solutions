// class Solution {
// public:
//     int majorityElement(vector<int>& nums) {
//         int n = nums.size();
//         unordered_map<int,int> mp;

//         for(auto x : nums) {
//             mp[x]++;
        
//             if(mp[x] > n/2) return x;
//         }

//         return -1;
//     }
// };


// boyer-moore-majority-vote-algorithm   //optimize

class Solution {
public:
    int majorityElement(vector<int>& nums) {
        int n = nums.size();
        int maj = nums[0];
        int count = 1;

        for(int i = 1; i < n; i++) {
            if(count == 0) {
                maj = nums[i];
                count = 1;
            }
            else if(nums[i] == maj) count++;
            else count--;
        }
        return maj;
    }
};

