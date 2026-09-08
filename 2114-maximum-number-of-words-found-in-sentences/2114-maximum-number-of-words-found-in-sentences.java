class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxWords = 0;
        for(int i = 0; i < sentences.length; i++) {
            String str = sentences[i];
            int count = 1;
            for(int j = 0; j < sentences[i].length(); j++) {
                if(str.charAt(j) == ' ') count++;
            }
            if(count > maxWords) maxWords = count;

        }
        return maxWords;
    }
}