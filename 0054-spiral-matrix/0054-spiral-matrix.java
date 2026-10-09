class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> ans = new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;
        int dir = 0;
        int top = 0;
        int bottom = m-1;
        int left = 0;
        int right = n-1;
        /*
        dir : 0 - L to R
            : 1 - T to B
            : 2 - R to L
            : 3 - B to T
        */
        while(top <= bottom && left <= right) {
            if(dir == 0) {
                for(int i = left; i <= right; i++) {
                    ans.add(matrix[top][i]);
                }
                top++;
            }

            if(dir == 1) {
                for(int i = top; i <= bottom; i++) {
                    ans.add(matrix[i][right]);
                }
                right--;
            }

            if(dir == 2) {
                for(int i = right; i >= left; i--) {
                    ans.add(matrix[bottom][i]);
                }
                bottom--;
            }

            if(dir == 3) {
                for(int i = bottom; i >= top; i--) {
                    ans.add(matrix[i][left]);
                }
                left++;  
            }
            dir++;
            if(dir > 3) dir = 0;
        }
        return ans;
    }
}