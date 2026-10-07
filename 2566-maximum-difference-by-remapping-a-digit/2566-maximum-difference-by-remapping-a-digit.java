class Solution {
    public int minMaxDifference(int num) {
        String str = String.valueOf(num);
        char maxTarget  = '9';
        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) != '9') {
                maxTarget = str.charAt(i);
                break;
            }
        }
        char minTarget = str.charAt(0);

        String maxStr = str.replace(maxTarget, '9');
        String minStr = str.replace(minTarget, '0');

        return Integer.parseInt(maxStr) - Integer.parseInt(minStr);
    }
}