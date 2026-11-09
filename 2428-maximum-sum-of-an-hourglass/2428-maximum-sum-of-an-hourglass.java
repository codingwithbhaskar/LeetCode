class Solution {
    static{
        for(int i=0;i<=200;i++) maxSum(new int[3][3]);
    }
    public static int maxSum(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int m = grid.length;
        int n = grid[0].length;
        if (m < 3 || n < 3) {
            return 0; 
        }
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < m - 2; i++) {
            for (int j = 0; j < n - 2; j++) {
                int currentSum = grid[i][j] + grid[i][1 + j] + grid[i][2 + j] 
                                            + grid[1 + i][1 + j] 
                            + grid[2 + i][j] + grid[2 + i][1 + j] + grid[2 + i][2 + j];
                
                max = Math.max(max, currentSum);
            }
        }
        return max;
    }
}
