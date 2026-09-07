class Solution {
    public int reverseDegree(String s) {
        int sum = 0;
        for(int i = 0; i < s.length(); i++) {
           int revIdx = ('z' - s.charAt(i));
           sum += (revIdx+1)*(i+1);
        }
        return sum;   
    }
}