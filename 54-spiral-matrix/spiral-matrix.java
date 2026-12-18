class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int m = matrix.length;
        if(m == 0) return new ArrayList<>();
        int n = matrix[0].length;
        int r1 = 0;
        int c1 = 0;
        int r2 = m-1;
        int c2 = n-1;

        while(list.size() < m* n){

            for(int j = c1; j <= c2 && list.size() < m* n ; ++j){
                list.add(matrix[r1][j]);
            }
            for(int i = r1+1; i <= r2-1 && list.size() < m* n; ++i){
                list.add(matrix[i][c2]);
            }
            for(int j = c2; j >= c1 && list.size() < m* n ; --j){
                list.add(matrix[r2][j]);
            }
            for(int i = r2-1; i >= r1+1 && list.size() < m* n; --i){
                list.add(matrix[i][c1]);
            }
            ++r1;
            ++c1;
            --r2;
            --c2;
        }
        return list;
    }
}