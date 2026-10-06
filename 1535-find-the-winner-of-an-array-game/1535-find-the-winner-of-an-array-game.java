class Solution {
    public int getWinner(int[] arr, int k) {
        int winner = arr[0];
        int consecutiveWins = 0;
        for(int i = 1; i < arr.length; i++) {
            if(winner < arr[i]) {
                winner = arr[i];
                consecutiveWins = 1;
            }
            else consecutiveWins++;
            if(consecutiveWins == k) return winner;
        }
        
        return winner;
        
    }
}