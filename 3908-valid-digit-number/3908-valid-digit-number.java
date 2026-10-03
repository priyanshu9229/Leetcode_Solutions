class Solution {
    public boolean validDigit(int n, int x) {
        String num = String.valueOf(n);
        if(num.charAt(0) - '0' == x) return false;
        return num.contains(String.valueOf(x));
    }
}