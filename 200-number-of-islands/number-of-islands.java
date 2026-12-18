class Solution {
private static final int[][] DIR = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int cnt = 0;
        for(int i = 0 ; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == '1'){
                    cnt++;
                    dfs(i,j,grid,m,n);
                }
            }
        }
        return cnt;
    }
    public void dfs(int i, int j, char[][] grid, int m , int n){
        grid[i][j] = 0;
        for(int[] dir : DIR){
            int nr = dir[0]+i;
            int nc = dir[1]+j;
            if(nr >= 0 && nc >= 0 && nr < m && nc < n && grid[nr][nc] == '1'){
                dfs(nr,nc,grid,m,n);
            }
        }
        return;
    }
}