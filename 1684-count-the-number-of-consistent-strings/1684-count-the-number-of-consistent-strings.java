class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int consistentCount = 0;
        for (int i = 0; i < words.length; i++) {
            String currentWord = words[i];
            boolean isValid = true; 

            
            for (int j = 0; j < currentWord.length(); j++) {
                char ch = currentWord.charAt(j);
                
               
                if (!allowed.contains(String.valueOf(ch))) {
                    isValid = false; 
                    break;            
                }
            }

            if (isValid) {
                consistentCount++;
            }
        }

        return consistentCount;
    }
}
