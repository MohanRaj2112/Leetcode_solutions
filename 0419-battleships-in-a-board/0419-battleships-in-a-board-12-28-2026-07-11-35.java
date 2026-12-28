class Solution {
    public void dfs(char[][] board , int i , int j){
        int n = board.length;
        int m = board[0].length;

        if(i < 0 || j < 0 || i >= n || j >= m || board[i][j] == '.'){
            return;
        }
        board[i][j] = '.';
        dfs(board , i - 1 , j);
        dfs(board , i + 1 , j);
        dfs(board , i , j - 1);
        dfs(board , i , j + 1);
    }

    public int countBattleships(char[][] board) {

        int n = board.length;
        int m = board[0].length;

        if(board == null || board.length == 0){
            return 0;
        }
        int cnt = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){

                if(board[i][j] == 'X'){
                    cnt++;

                    dfs(board , i , j);
                }
            }
        }
        return cnt;
        
    }
}