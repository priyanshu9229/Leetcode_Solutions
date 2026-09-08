class Solution {
    public int countCommas(int n) {
        int count = 0;
        for(int i = 1000; i <= n; i++) {
           int digit = Integer.toString(i).length();
           if(digit % 3 == 0)  count+=digit/3-1;
           else count += digit/3;
        }
        return count;

        
    }
}