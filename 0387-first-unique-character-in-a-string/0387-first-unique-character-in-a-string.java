class Solution {
    public int firstUniqChar(String s) {
        
        for(int i = 0; i < s.length(); i++) {
            int flag = 1;
            for(int j = 0; j < s.length(); j++){
                if(i != j && s.charAt(i) == s.charAt(j)) {
                    flag = 0;
                    break;
                }
               
            }
            if(flag == 1) return i;
        }
        return -1;
        
    }
}