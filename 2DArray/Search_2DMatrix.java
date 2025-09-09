public class Search_2DMatrix { // Leetcode 74
    public boolean searchMatrix(int[][] matrix, int target) { // O(n + m) time complexity
        int n = matrix.length;
        int m = matrix[0].length;
    
        int row = 0; // n-1
        int col = m-1; // 0
    
        while(row<n && col>=0){
            if(matrix[row][col] < target){
                row++;
            } else if(matrix[row][col] > target){
                col--;
            } else {
                return true;
            }
        }
    
        return false;
    }    
}
