class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder ans = new StringBuilder();
        
        for (String word : words) {
            int totalWeight = 0;
            
            // Sum the custom weights of all characters in the current word
            for (int i = 0; i < word.length(); i++) {
                char c = word.charAt(i);
                totalWeight += weights[c - 'a'];
            }
            
            // Take the total weight modulo 26
            int remainder = totalWeight % 26;
            
            // Map the result using reverse alphabetical order (0 -> 'z', 1 -> 'y', ..., 25 -> 'a')
            char mappedChar = (char) ('z' - remainder);
            ans.append(mappedChar);
        }
        
        return ans.toString();
    }
}
