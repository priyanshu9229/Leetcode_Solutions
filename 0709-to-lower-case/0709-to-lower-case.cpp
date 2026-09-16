class Solution {
public:
    string toLowerCase(string s) {
        string ans = "";
        for(int i = 0; i < s.length(); i++) {
            if(s[i] >= 'a' && s[i] <= 'z') ans+=s[i];
            else if(s[i] >= 'A' && s[i] <= 'Z') ans+= char(s[i] - 'A') + 'a';
            else ans += s[i];
        }
        return ans;
    }
};

