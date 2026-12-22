class Solution {
public:
    int minDeletion(string s, int k) {
        unordered_map<char, int> mp;
        for (int i = 0; i < s.size(); i++) {
            mp[s[i]]++;
        }
        
        if (mp.size() <= k) {
            return 0;
        }
        
        vector<int> freqs;
        for (auto& pair : mp) {
            freqs.push_back(pair.second);
        }
        
        sort(freqs.begin(), freqs.end());
        
        int deletions = 0;
        int typesToRemove = freqs.size() - k;
        for (int i = 0; i < typesToRemove; i++) {
            deletions += freqs[i];
        }
        
        return deletions;
    }
};
