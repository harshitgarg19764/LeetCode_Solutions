class Solution {
    public void createAdj(int[][] isConnected,ArrayList<ArrayList<Integer>> adj){
        for(int i=0;i<isConnected.length;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected[0].length;j++){
                if(isConnected[i][j]==1 && i!=j){
                    adj.get(i).add(j);
                }
            }
        }
    }
    public void dfs(ArrayList<ArrayList<Integer>> adj,boolean vis[],int curr){
        vis[curr]=true;
        for(int i=0;i<adj.get(curr).size();i++){
            if(!vis[adj.get(curr).get(i)]){
                dfs(adj,vis,adj.get(curr).get(i));
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        createAdj(isConnected,adj);
        boolean vis[] = new boolean[isConnected.length];
        int count =0;
        for(int i=0;i<isConnected.length;i++){
            if(!vis[i]){
                dfs(adj,vis,i);
                count++;
            }
        }
        return count;
    }
}