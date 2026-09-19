class Solution {
    public int numberOfBeams(String[] bank) {
        int beams = 0;
        int prevCount = 0;
        
        for(int i = 0; i < bank.length; i++) {
            int currCount = 0;
            for(int j = 0; j < bank[i].length(); j++) {
                if(bank[i].charAt(j) == '1') {
                    currCount++;
                }
            }
            if(currCount > 0) {
                beams += prevCount * currCount;
                prevCount = currCount;
            }
        }
        return beams;
    }
}
