class Solution {
public:
    int findCenter(vector<vector<int>>& edges) {
        
        unordered_map<int, int> mp;
        for(auto x : edges) {
            for(int i = 0; i < 2; i++) {
                mp[x[i]]++;
            }
        }

        for(auto it : mp) {
            if(it.second == edges.size()) return it.first;
        }
        return 0;
    }
};

//solve it by myself uing hashmap..


/*graph method

class Solution {
public:
    int findCenter(vector<vector<int>>& edges) {
        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }
        return edges[0][1];
    }
};

*/