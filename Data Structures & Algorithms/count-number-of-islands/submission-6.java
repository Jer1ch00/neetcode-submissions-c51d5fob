class Solution {
    int m;
    int n;
    public int numIslands(char[][] grid) {
        m = grid.length;
        n = grid[0].length;

        boolean[][] vis = new boolean[m][n];
        int count = 0;
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(!vis[i][j] && grid[i][j] == '1') {
                    f(i,j,grid,vis);
                    count++;
                }
            }
        }

        return count;
    }

    public void f(int i, int j, char[][] grid, boolean[][] vis) {
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || grid[i][j] == '0' || vis[i][j]) {
            return;
        }

        vis[i][j] = true;

        f(i+1,j,grid,vis);
        f(i-1,j,grid,vis);
        f(i,j+1,grid,vis);
        f(i,j-1,grid,vis);
    }
}
