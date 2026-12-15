class Solution {
    List<int[]> list = new ArrayList<>();
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(land[i][j] == 1){
                    int[] endR_C = new int[2];
                    dfs(i,j,land,endR_C);
                    list.add(new int[]{i,j,endR_C[0],endR_C[1]});
                }
            }
        }
        return list.toArray(new int[list.size()][]);
    }
    public void dfs(int row,int col, int[][] land,int[] endR_C){
        land[row][col] = 0;
        int n = land.length;
        int m = land[0].length;
        int[][] dir = {{-1,0},{0,-1},{1,0},{0,1}};
        for(int[] dr : dir){
            int nr = row + dr[0];
            int nc = col + dr[1];
            endR_C[0] = Math.max(row,endR_C[0]);
            endR_C[1] = Math.max(col,endR_C[1]);
           if (nr >= 0 && nr < n && nc >= 0 && nc < m && land[nr][nc] == 1) {
                dfs(nr, nc, land, endR_C);
            }
        }
    }
}