public class Search_a2DMatrix { // O(n*m) worst 
    public boolean searchMatrix(int[][] matrix, int target) { //Leetcode 74 but Binary search
        for (int i=0 ; i<matrix.length; i++) {
            for(int j=0; j<matrix[0].length; j++) {
                if(matrix[i][j] == target) {
                    return true;
                }
            }
        }
        return false;
    }
}
