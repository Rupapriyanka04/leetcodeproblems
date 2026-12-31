class Solution {
    public int findCenter(int[][] edges) {
        int t1=edges[0][0],t2=edges[0][1];
        int c1=1,c2=1;
        for(int i=1;i<edges.length;i++) {
            for(int j=0;j<2;j++) {
                 if(edges[i][j]==t1)
                      c1++;
                  if(edges[i][j]==t2)
                      c2++;
            }
        }
        if(c1==edges.length)
           return t1;
        else
            return t2;
    }
}