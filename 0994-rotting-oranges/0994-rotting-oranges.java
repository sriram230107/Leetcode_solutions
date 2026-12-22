class Solution {
    class pair
    {
        int row;
        int col;
        pair(int row,int col)
        {
            this.row=row;
            this.col=col;
        }
    }
    public int orangesRotting(int[][] grid) {
        Queue<pair> q=new LinkedList<>();
        int[][] vis=new int[grid.length][grid[0].length];
        int count=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==2)
                {
                    q.offer(new pair(i,j));
                }
                if(grid[i][j]==1)
                {
                    count++;
                }
            }
        }
        if(count==0)
        {
            return 0;
        }
        int []dr=new int[]{0,1,0,-1};
        int []dc=new int[]{1,0,-1,0};
        int l=0;
        while(!q.isEmpty())
        {
            l++;
            int s=q.size();
            for(int st=0;st<s;st++)
            {
                int r=q.peek().row;
                int c=q.peek().col;
                q.poll();
                for(int i=0;i<4;i++)
                {
                    int nr=r+dr[i];
                    int nc=c+dc[i];
                    if(nr>=0 && nr<grid.length && nc>=0 && nc<grid[0].length && grid[nr][nc]==1 && vis[nr][nc]!=1)
                    {
                        q.offer(new pair(nr,nc));
                        count--;
                        vis[nr][nc]=1;
                    }

                }
            }
        }
        return count==0 ? l-1:-1;
    }
}