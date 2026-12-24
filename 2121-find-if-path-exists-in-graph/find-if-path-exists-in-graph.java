class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i = 0; i < n; i++) adjList.add(new ArrayList<>());
        for(int[] edg : edges){
            adjList.get(edg[0]).add(edg[1]);
            adjList.get(edg[1]).add(edg[0]);
        }
        boolean[] vis = new boolean[n];
        return dfs(source,destination,adjList,vis);
    }
    public boolean dfs(int node, int target, List<List<Integer>> adj,boolean[] vis){
        if(node == target) return true;
        vis[node] = true;
        for(int ele : adj.get(node)){
            if(!vis[ele] && dfs(ele,target,adj,vis)){
                return true;
            }
        }
        return false;
    }
}