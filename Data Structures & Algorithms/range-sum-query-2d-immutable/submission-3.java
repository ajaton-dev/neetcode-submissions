/*
 * @lc app=leetcode id=304 lang=java
 *
 * [304] Range Sum Query 2D - Immutable
 */

// @lc code=start

class NumMatrix {
    int[][] m;
    int[][] pre;
    public static int[][] createPrefixSum(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new int[1][1];
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        // Padded by +1 to automatically handle edge/boundary elements safely
        int[][] prefix = new int[rows + 1][cols + 1];

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                prefix[i][j] = matrix[i - 1][j - 1] 
                             + prefix[i - 1][j] 
                             + prefix[i][j - 1] 
                             - prefix[i - 1][j - 1];
            }
        }
        return prefix;
    }
    
    public NumMatrix(int[][] matrix) {
        m = Arrays.stream(matrix)
                     .map(int[]::clone)
                     .toArray(int[][]::new);
        pre = new int[m.length][m[0].length];
        for(int i = 0 ; i<m.length ; i++){
            int sum = 0;
            for(int j = 0 ; j<m[i].length ; j++){
                pre[i][j] = m[i][j] + sum;  
                sum += m[i][j];
            }
        }
        // System.out.println(Arrays.deepToString(pre));
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        int sum = 0;
        for(int i = row1 ; i <= row2 ; i++){
            if(col1 != 0){
                sum += pre[i][col2] - pre[i][col1 - 1];
            }else{
                sum += pre[i][col2];
            }   
        }
        return sum;
    }
}


/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */
// @lc code=end

