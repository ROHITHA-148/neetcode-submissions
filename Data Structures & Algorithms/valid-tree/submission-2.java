class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> graph=new ArrayList<>();
        boolean[] visited=new boolean[n];
        boolean result=true;
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        if(edges.length!=n-1){
            return false;
        }
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        result=dfs(-1,0,visited,graph);
        if(!result){
            return false;
        }
        for(int i=0;i<n;i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }

    public boolean dfs(int p,int i,boolean[] visited, List<List<Integer>> graph){
               visited[i]=true;
               for(int neighbor:graph.get(i)){
                    if(visited[neighbor] && neighbor!=p ){
                        return false;
                    }
                    if(!visited[neighbor]){
                        boolean temp=dfs(i,neighbor,visited,graph);
                        if(!temp){
                            return false;
                        }
                    }
               }
               return true;
    }
}
