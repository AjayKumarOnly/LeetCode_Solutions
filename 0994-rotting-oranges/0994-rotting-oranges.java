class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int fresh = 0 , time = 0;
        Queue<int[]> q = new LinkedList<>();

        for(int i = 0;i < n ; i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 2){
                    q.offer(new int[]{i,j,0});
                }
                else if(grid[i][j]==1) fresh++;
            }
        }

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int row = curr[0] , col = curr[1] , t = curr[2];
            time = Math.max(t,time);

            int[] dy = {-1,0,1,0};
            int[] dx = {0,1,0,-1};
            
            for(int i=0;i<4;i++){
                int newRow = row + dx[i] , newCol = col + dy[i];
                if(newRow >= 0 && newRow < n && newCol >= 0 && newCol < m && grid[newRow][newCol] == 1 ){
                    grid[newRow][newCol] = 2;
                    fresh--;
                    q.offer(new int[]{newRow,newCol,t+1});
                }
            }

        }
        return (fresh == 0) ? time : -1;
    }
}