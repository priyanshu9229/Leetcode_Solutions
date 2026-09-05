class Solution {
    public int alternateDigitSum(int n) {
        String str = Integer.toString(n);
        int even = 0;
        int odd = 0;
        for(int i = 0; i < str.length(); i++) {
            if(i%2 == 0) {
                even+=(int)(str.charAt(i) - '0');
            }
            else odd+=(int)(str.charAt(i) - '0');
        }
        return even - odd;
    }
}