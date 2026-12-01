/*
 * @lc app=leetcode id=304 lang=java
 *
 * [304] Range Sum Query 2D - Immutable
 */

// @lc code=start

class NumMatrix {
    int[][] pre;
    public NumMatrix(int[][] matrix) {
        pre = new int[matrix.length][matrix[0].length];
        for(int i = 0 ; i<matrix.length ; i++){
            int sum = 0;
            for(int j = 0 ; j<matrix[i].length ; j++){
                pre[i][j] = matrix[i][j] + sum;  
                sum += matrix[i][j];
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

