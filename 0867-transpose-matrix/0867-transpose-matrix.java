class Solution {
    public int[][] transpose(int[][] matrix) {
        int row = matrix.length;
        int colum = matrix[0].length;
        int[][] res = new int[colum][row];
        for(int i = 0; i < row; i++){
            for(int j = 0; j < colum; j++){
                res[j][i] = matrix[i][j];
            }
        }
        return res;

    }
}