class Solution {
    public boolean checkIfPangram(String sentence) {
        int count = 0;
        for(char i = 'a'; i <= 'z'; i++) {
            if(sentence.contains(String.valueOf(i))) count++;

        }
        if(count == 26) return true;
        return false;
        
    }
}