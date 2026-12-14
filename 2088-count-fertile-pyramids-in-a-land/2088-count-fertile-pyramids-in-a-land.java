class Solution {
    
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int result=0;

        int[][]track = new int[m][n];
        for(int j=0;j<n;j++){
            track[0][j]=grid[0][j];
        }

        for(int i=1;i<m;i++){
            for(int j=1;j<n-1;j++){
                track[i][0] = grid[i][0];       
                track[i][n - 1] = grid[i][n - 1];
                if(grid[i][j]== 1 && grid[i-1][j]==1 ){
                    track[i][j]=Math.min(track[i-1][j-1],track[i-1][j+1]) + 1;
                    result +=track[i][j]-1;

                }else if (grid[i][j] == 1) { 
                    track[i][j] = 1;
                }
            }
        }

        int[][]grid2=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                grid2[i][j]= grid[m-i-1][j];
            }
        }
        for(int i=0;i<m;i++){
            Arrays.fill(track[i],0);
        }
        for(int j=0;j<n;j++){
            track[0][j]=grid2[0][j];
        }

        for(int i=1;i<m;i++){
            for(int j=1;j<n-1;j++){
                track[i][0] = grid2[i][0];        
                track[i][n - 1] = grid2[i][n - 1];
                if(grid2[i][j]== 1 && grid2[i-1][j]==1 ){
                    track[i][j]=Math.min(track[i-1][j-1],track[i-1][j+1]) + 1;
                    result +=track[i][j]-1;

                }else if (grid2[i][j] == 1) { 
                    track[i][j] = 1;
                }
            }
        }

        return result;
        
    }
}