class Solution {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        boolean sq1 = (coordinate1.charAt(0) - 'a' + coordinate1.charAt(1) - '0') % 2 != 0;

        boolean sq2 = (coordinate2.charAt(0) - 'a' + coordinate2.charAt(1) - '0') % 2 != 0;
        return sq1 == sq2;
    }
}