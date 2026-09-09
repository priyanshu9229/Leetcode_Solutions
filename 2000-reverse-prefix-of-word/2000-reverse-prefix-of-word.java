// class Solution {
//     public String reversePrefix(String word, char ch) {
//         for (int i = 0; i < word.length(); i++) {
//             if (word.charAt(i) == ch) {
//                 StringBuilder str = new StringBuilder(word.substring(0, i + 1));
//                 str.reverse();
                
//                 return str.toString() + word.substring(i + 1);
//             }
//         }
        
//         return word; 
//     }
// }

class Solution {
    public String reversePrefix(String word, char ch) {
        int idx = word.indexOf(ch); 
        if (idx == -1) {
            return word;
        }
    
        StringBuilder prefix = new StringBuilder(word.substring(0, idx + 1));
        prefix.reverse();
        
        return prefix.toString() + word.substring(idx + 1);
    }
}