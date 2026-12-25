/*class Solution {
public:
    bool containsDuplicate(vector<int>& nums) {
        int n = nums.size();
        unordered_map<int, int> mp;

        for(int i = 0; i < n; i++) {
            mp[nums[i]]++;
        }
        for(auto it : mp) {
            if(it.second > 1) return true;
        }
        
        return false;
    }
};*/


//optimized

class Solution {
public:
    bool containsDuplicate(vector<int>& nums) {
        unordered_map<int, int>freq;
        for(int x : nums){
            freq[x]++;
            if(freq[x] > 1) {
                return true;
            }
        }
        return false;
    }
};