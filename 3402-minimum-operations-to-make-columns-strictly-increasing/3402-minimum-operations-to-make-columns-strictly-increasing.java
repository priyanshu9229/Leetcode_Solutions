class Solution {
    public int minimumOperations(int[][] grid) {
        int count = 0;
        int rows = grid.length;
        int cols = grid[0].length;
        for(int i = 0; i < cols; i++) {
            for(int j = 0; j < rows-1; j++) {
                if(grid[j][i] >= grid[j+1][i]) {
                    count += grid[j][i] - grid[j+1][i] + 1;
                    grid[j+1][i] += grid[j][i] - grid[j+1][i] + 1;
                }
            }
        }
        return count;

        
    }
}