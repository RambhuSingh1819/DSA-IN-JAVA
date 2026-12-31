class Solution {
    public int findCenter(int[][] edges) {
        // int n = edges.length+1;
        // List<List<Integer>> adj = new ArrayList<>(n+1);
        // for(int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        // for(int[] ele : edges){
        //     adj.get(ele[0]).add(ele[1]);
        //     adj.get(ele[1]).add(ele[0]);
        // }
        // for(int i = 1; i <= n; i++){
        //     if(adj.get(i).size() == n-1) return i;
        // }
        // return -1;
        if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) return edges[0][0];
        else return edges[0][1];
    }
}