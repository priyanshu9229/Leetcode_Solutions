class Solution {
    public String reversePrefix(String s, int k) {
        String rev = s.substring(0,k);
        StringBuilder ans = new StringBuilder(rev);
        String str = "";
        if(s.length() > k) {
            str = s.substring(k,s.length());
        }
        return ans.reverse().toString() + str;
        
    }
}