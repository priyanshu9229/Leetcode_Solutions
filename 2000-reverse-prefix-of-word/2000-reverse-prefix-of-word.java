class Solution {
    public String reversePrefix(String word, char ch) {
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == ch) {
                StringBuilder str = new StringBuilder(word.substring(0, i + 1));
                str.reverse();
                
                return str.toString() + word.substring(i + 1);
            }
        }
        
        return word; 
    }
}