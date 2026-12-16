class Solution {
    class DSU{
        int[]parent;
        int[]size;
        DSU(int n){
            parent= new int[n*n];
            size = new int[n*n];

            for(int i=0;i<n*n;i++){
                parent[i]=i;
                size[i]=1;
            }
        }

        int find(int x){
            if(parent[x]==x){
                return x;
            }
            return find(parent[x]);
        }

        void union(int u , int v){
            int parU = find(u);
            int parV = find(v);

            if(parU == parV) return;
            else if(size[parU]<=size[parV]){
                parent[parU]=parV;
                size[parV]+=size[parU];

            }else{
                parent[parV]=parU;
                size[parU]+=size[parV];
            }
        }
        int sizeOf(int x){
            return size[find(x)];
        }
    }

    private boolean isValid(int row , int col ,int size){
        if(row>=0 && row <size && col>=0 && col<size){
            return true;
        }
        return false;
    }
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        DSU ds = new DSU(n);
        int[]dr ={-1,0,1,0};
        int[]dc = {0,-1,0,1};
        for(int row=0;row<n;row++){
            for(int col=0;col<n;col++){
                if(grid[row][col]==0)continue;
                
                for(int i=0;i<4;i++){
                    int adjR =row + dr[i];
                    int adjC = col + dc[i];
                    if(isValid(adjR,adjC,n) && grid[adjR][adjC]==1){
                        int node = row*n + col;
                        int adjNode = adjR*n + adjC;
                        ds.union(node,adjNode);
                    }
                }
            }
        }
        int maxIsland =0;
        for(int row=0;row<n;row++){
            for(int col=0;col<n;col++){
                if(grid[row][col]==1)continue;
                HashSet<Integer> set = new HashSet<>();
                int island=1;
                for(int i=0;i<4;i++){
                    int adjR = row + dr[i];
                    int adjC = col + dc[i];
                    if(isValid(adjR,adjC,n) && grid[adjR][adjC]==1){
                        
                        int adjNode = adjR*n + adjC;
                        set.add(ds.find(adjNode));
                        
                    }

                }
                for(int x : set){
                    island+=ds.sizeOf(x);

                }
                maxIsland = Math.max(maxIsland,island);
            }
        }

        return maxIsland == 0 ? n*n : maxIsland ;


        
    }
}