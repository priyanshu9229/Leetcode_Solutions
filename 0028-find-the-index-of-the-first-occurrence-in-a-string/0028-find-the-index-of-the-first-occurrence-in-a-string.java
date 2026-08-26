class Solution {
    public int strStr(String haystack, String needle) {
        int needleLen = needle.length();
        int haystackLen = haystack.length();
        // StringBuilder str = new StringBuilder(haystack);
        for(int i = 0; i < haystackLen-needleLen+1; i++) {
            if(haystack.substring(i,i+needleLen).equals(needle)) {
                return i;
            }
        }
        return -1;
        
    }
}