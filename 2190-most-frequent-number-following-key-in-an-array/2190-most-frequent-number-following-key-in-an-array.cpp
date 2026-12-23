class Solution {
public:
    int mostFrequent(vector<int>& nums, int key) {
        unordered_map<int, int> mp;

        int n = nums.size();

        for(int i = 0; i < n - 1; i++) {
            if(nums[i] == key) {
                mp[nums[i + 1]]++;
            }
        }

        int ans = 0;
        int maxi = 0;

        for(auto p : mp) {
            if(p.second > maxi) {
                maxi = p.second;
                ans = p.first;
            }
        }

        return ans;
    }
};