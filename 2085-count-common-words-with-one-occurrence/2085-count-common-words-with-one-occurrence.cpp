// class Solution {
// public:
//     int countWords(vector<string>& words1, vector<string>& words2) {
//         unordered_map<string, int> mp1;
//         unordered_map<string, int> mp2;
//         for(auto x : words1) {
//             mp1[x]++;
//         }
//         for(auto x : words2) {
//             mp2[x]++;
//         }
//         int count = 0;
//         for(auto it1 : mp1) {
//             for(auto it2 : mp2) {
//                 if(it1.second == 1 &&  it2.second == 1 && it1.first == it2.first) count++;
//             }
            
//         }
//         return count;
//     }
// };

// above solve by me 

/*optimized*/

class Solution {
public:
    int countWords(vector<string>& words1, vector<string>& words2) {
        unordered_map<string, int> mp1, mp2;
        
        for (auto x : words1) mp1[x]++;
        for (auto x : words2) mp2[x]++;
        
        int count = 0;
        for (auto it : mp1) {
            // Directly check if the word has frequency 1 in both maps
            if (it.second == 1 && mp2[it.first] == 1) {
                count++;
            }
        }
        
        return count;
    }
};
