class thirtyfour {
    public int getMaximumGold(int[][] grid) {
        int maxg=0;
        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length; j++){
                if(grid[i][j]!=0){
                   maxg=Math.max(sum(grid,i,j,0),maxg);
                }
            }
        }
        return maxg;
    }
   public int  sum(int [][]g,int r, int c,int sum){  
        if(r<0 || c<0 || r>g.length-1|| c>g[0].length-1|| g[r][c]==0){
            return sum;
        }
        
       int t=g[r][c];
       sum=sum+t;
       g[r][c]=0;
      int a1= Math.max(sum(g,r+1,c,sum+g[r][c]),sum(g,r-1,c,sum));
        int a2= Math.max(sum(g,r,c+1,sum+g[r][c]),sum(g,r,c-1,sum));
        int ans=Math.max(a1,a2);
        g[r][c]=t;
        return ans;


    }
}