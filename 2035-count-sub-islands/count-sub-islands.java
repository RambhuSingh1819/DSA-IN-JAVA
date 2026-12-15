class Solution {
    private static final int[][] DIR = {{-1, 0}, {0, -1}, {1, 0}, {0, 1}};

    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int n = grid1.length;
        int m = grid1[0].length;
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid2[i][j] == 1 && grid1[i][j] == 1) {
                    if (dfs(i, j, grid1, grid2, n, m)) {
                        cnt++;
                    }
                }
            }
        }

        return cnt;
    }

    private boolean dfs(int row, int col, int[][] grid1, int[][] grid2, int n, int m) {
        grid2[row][col] = 0;
        boolean isSubIsland = true;

        for (int[] d : DIR) {
            int nr = row + d[0];
            int nc = col + d[1];
            if (nr >= 0 && nr < n && nc >= 0 && nc < m && grid2[nr][nc] == 1) {
                if (grid1[nr][nc] != 1) {
                    isSubIsland = false;
                    dfs0(nr, nc, grid2, n, m);
                } else {
                    if (!dfs(nr, nc, grid1, grid2, n, m)) {
                        isSubIsland = false;
                    }
                }
            }
        }

        return isSubIsland;
    }

    private void dfs0(int row, int col, int[][] grid2, int n, int m) {
        grid2[row][col] = 0;
        for (int[] d : DIR) {
            int nr = row + d[0];
            int nc = col + d[1];
            if (nr >= 0 && nr < n && nc >= 0 && nc < m && grid2[nr][nc] == 1) {
                dfs0(nr, nc, grid2, n, m);
            }
        }
    }
}