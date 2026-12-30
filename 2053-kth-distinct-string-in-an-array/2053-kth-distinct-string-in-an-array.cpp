class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
        int n = arr.size();
        int count = 0;
        unordered_map<string, int>mp;

        for(auto x : arr) {
            mp[x]++;
        }

        for(int i = 0; i < n; i++) {
            if(mp[arr[i]] == 1) {
                count++;
                if(count == k) return arr[i];
            }
        }
        return "";
    }
};