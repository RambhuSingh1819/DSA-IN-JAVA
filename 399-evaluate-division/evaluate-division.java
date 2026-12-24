class Solution {
    private static class Edge {
        String to;
        double weight;

        Edge(String to, double weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public double[] calcEquation(List<List<String>> equations,double[] values,List<List<String>> queries) {

        Map<String, List<Edge>> graph = new HashMap<>();

        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            double val = values[i];

            graph.computeIfAbsent(a, k -> new ArrayList<>()).add(new Edge(b, val));
            graph.computeIfAbsent(b, k -> new ArrayList<>()).add(new Edge(a, 1.0 / val));
        }
        double[] ans = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            String src = queries.get(i).get(0);
            String dst = queries.get(i).get(1);

            if (!graph.containsKey(src) || !graph.containsKey(dst)) {
                ans[i] = -1.0;
            } else if (src.equals(dst)) {
                ans[i] = 1.0;
            } else {
                Set<String> visited = new HashSet<>();
                ans[i] = dfs(graph, src, dst, 1.0, visited);
            }
        }
        return ans;
    }
    private double dfs(Map<String, List<Edge>> graph,String curr,String target,double accProduct,Set<String> visited){
        if (curr.equals(target)) {
            return accProduct;
        }
        visited.add(curr);

        for (Edge edge : graph.get(curr)) {
            if (!visited.contains(edge.to)) {
                double res = dfs(graph, edge.to, target, accProduct * edge.weight, visited);
                if (res != -1.0) {
                    return res;
                }
            }
        }
        return -1.0;
    }
}
