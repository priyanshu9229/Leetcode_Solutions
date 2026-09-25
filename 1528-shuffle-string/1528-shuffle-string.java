// class Solution {
//     public String restoreString(String s, int[] indices) {
//         String ans = "";
//         for(int i = 0; i < s.length(); i++) {
//             for(int j = 0; j < s.length(); j++) {
//                 if(indices[j] == i){
//                     ans += s.charAt(j);
//                 }
//             }
//         }
//         return ans;
//     }
// }

class Solution {
    public String restoreString(String s, int[] indices) {
        char[] result = new char[s.length()];

        for (int i = 0; i < s.length(); i++) {
            result[indices[i]] = s.charAt(i);
        }

        return new String(result);
    }
}