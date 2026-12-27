class Solution {
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j] == word.charAt(0) && dfs(i,j,1,board,word)){
                    return true;
                }
            }
        }
        return false;
    }
    private boolean dfs(int row , int col , int start , char[][] board , String word){
        int n = board.length;
        int m = board[0].length;

        if(start == word.length()) return true;

        int[] dx = {0,1,0,-1};
        int[] dy = {-1,0,1,0};

        char temp = board[row][col];
        board[row][col] = '#';

        for(int i=0;i<4;i++){
            int newRow = row + dx[i] , newCol = col + dy[i];
            if(newRow >= 0 && newRow < n && newCol >= 0 && newCol < m){
                if(board[newRow][newCol] == word.charAt(start)){
                    if(dfs(newRow,newCol,start+1,board,word)) return true;
                }
                
            }
        }
        board[row][col] = temp;
        return false;
    }
}