class Solution {
public:
    int mostFrequentEven(vector<int>& nums) {
        int n = nums.size();
        unordered_map<int,int> mp;

        for(int i = 0; i < n; i++) {
            if(nums[i] % 2 == 0) {
                mp[nums[i]]++;
            }
        }

        int max_freq = 0;
        int ans = -1;

        for(auto it : mp) {
            int element = it.first;
            int freq = it.second;
            if(freq > max_freq || (freq == max_freq && element < ans)) {
                max_freq = freq;
                ans = element;
            }
        }
        return ans;
    }
};