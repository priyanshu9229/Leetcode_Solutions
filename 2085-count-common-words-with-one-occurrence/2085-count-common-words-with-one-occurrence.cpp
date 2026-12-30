class Solution {
public:
    int countWords(vector<string>& words1, vector<string>& words2) {
        unordered_map<string, int> mp1;
        unordered_map<string, int> mp2;
        for(auto x : words1) {
            mp1[x]++;
        }
        for(auto x : words2) {
            mp2[x]++;
        }
        int count = 0;
        for(auto it1 : mp1) {
            for(auto it2 : mp2) {
                if(it1.second == 1 &&  it2.second == 1 && it1.first == it2.first) count++;
            }
            
        }
        return count;
    }
};