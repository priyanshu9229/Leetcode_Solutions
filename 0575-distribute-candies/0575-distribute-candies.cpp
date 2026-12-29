class Solution {
public:
    int distributeCandies(vector<int>& candyType) {
        int n = candyType.size();
        unordered_set<int> s;
        for(int x : candyType) {
            s.insert(x);
        }

        if(n/2 <= s.size()) return n/2;

        return s.size();
        
    }
};