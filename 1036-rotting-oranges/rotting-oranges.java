class Solution {
    int[][] dir = {{1,0},{0,1},{-1,0},{0,-1}};
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int fresh = 0, cnt = 0;
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(grid[i][j] == 1) fresh++;
                else if(grid[i][j] == 2) q.add(new int[]{i,j});
            }
        }
        while(!q.isEmpty() && fresh > 0){
            int size = q.size();
            cnt++;
            for(int i = 0; i<size; i++){
                int[] cur = q.poll();
                for(int[] d : dir){
                    int r = cur[0]+d[0];
                    int c = cur[1]+d[1];
                    if(r >= 0 && c>= 0 && r < n && c < m && grid[r][c] == 1){
                        grid[r][c] = 2;
                        fresh--;
                        q.add(new int[]{r,c});
                    }
                }
            }
        }
        return fresh == 0 ? cnt : -1;
    }
}