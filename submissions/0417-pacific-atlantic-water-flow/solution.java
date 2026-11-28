class Solution {
    int m, n;
    int[][] heights;
    boolean[][] pacific;
    boolean[][] atlantic;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        this.heights = heights;
        m = heights.length;
        n = heights[0].length;
        pacific = new boolean[m][n];
        atlantic = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            dfs(i, 0, pacific);
            dfs(i, n - 1, atlantic);
        }

        for (int j = 0; j < n; j++) {
            dfs(0, j, pacific);
            dfs(m - 1, j, atlantic);
        }
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i][j] && atlantic[i][j]) {

                    result.add(Arrays.asList(i, j));
                }
            }
        }
        return result;
    }
    public void dfs(int r, int c, boolean[][] visited) {
        if (r < 0 || c < 0 || r >= m || c >= n)
            return;
        if (visited[r][c])
            return;
        visited[r][c] = true;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];
            if (nr >= 0 && nc >= 0 && nr < m && nc < n) {
                if (heights[nr][nc] >= heights[r][c]) {
                    dfs(nr, nc, visited);
                }
            }
        }
    }
}

