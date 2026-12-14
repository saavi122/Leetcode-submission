class Solution {
    int[][] dir = {{1,0},{0,1},{-1,0},{0,-1}};
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(board[i][j] == word.charAt(0)){
                    if(dfs(board,word,i,j,0)) return true;
                }
            }
        }
        return false;
    }

    public boolean dfs(char[][] b, String w, int i, int j, int idx){
        if(idx == w.length()) return true;
        if(i < 0 || i >= b.length || j < 0 || j >= b[0].length || b[i][j] != w.charAt(idx)) return false;
        if(idx == w.length()-1) return true;
        char temp = b[i][j];
        b[i][j] = '1';
        
        for(int[] d : dir){
            int r = i+d[0];
            int c = j+d[1];
            if(dfs(b,w,r,c,idx+1)){
                b[r][c] = temp;
                return true;
            }
        }
        b[i][j] = temp;
        return false;
    }
}