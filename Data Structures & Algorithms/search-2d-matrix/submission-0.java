class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int i=0;i<matrix.length;i++){
            if(matrix[i][0]<=target && target<=matrix[i][matrix[0].length-1]){
                int left=0;
                int right=matrix[0].length;
                while(left<=right){
                    int mid=(left+right)/2;
                    if(matrix[i][mid]==target) return true;
                    if(matrix[i][mid]>target){
                        right--;
                    }else{
                        left++;
                    }
                }
            }
        }
        return false;
    }
}
