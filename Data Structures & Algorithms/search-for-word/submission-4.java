class Solution {
    private Set<List<Integer>> curSet = new HashSet<>();
    private char[][] board;
    private String word;
    private int n, m;
    private boolean[][] visited;
    public boolean exist(char[][] board, String word) {
        this.word = word;
        this.board = board;
        n = board.length; m = board[0].length;
        visited = new boolean[n][m];
        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {
                if (dfs(i, j, 0)) return true;
            }
        }

        return false;
        
    }
    private boolean dfs(int i, int j, int idx) {
        if (idx == word.length()) return true;
        if (
            i<0 || j<0 || i>=n || j>=m || word.charAt(idx) != board[i][j] ||
            visited[i][j]
        ) return false;

        visited[i][j] = true;
        boolean res = (
            dfs(i+1, j, idx+1) || dfs(i-1, j, idx+1) || 
            dfs(i, j+1, idx+1) || dfs(i, j-1, idx+1)
        );
        visited[i][j] = false;
        return res;
    }
    
}



// 4^10
// 2^20