class Solution {
    public int findCenter(int[][] edges) {
        int u=edges[0][0] ,v=edges[0][1];
        int u1=edges[1][0],v1=edges[1][1];
        return (u==u1||u==v1)?u:v;
    }
}