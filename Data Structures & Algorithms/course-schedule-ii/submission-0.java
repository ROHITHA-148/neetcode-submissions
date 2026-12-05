class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Stack<Integer> s=new Stack<>();
        boolean[] visited= new boolean[numCourses];
        boolean[] curr= new boolean[numCourses];
        List<List<Integer>> graph= new ArrayList<>();
        boolean result=true;
        for(int i=0;i<numCourses;i++){
            graph.add(new ArrayList());
        }
        for(int[] edge: prerequisites){
            int u=edge[0];
            int v=edge[1];
            graph.get(v).add(u);
        }
        for(int i=0;i<numCourses;i++){
            result=dfs(i, prerequisites, visited,curr, s, graph);
            if(result==false){
                 return new int[0];
            }
        }
        if(s.isEmpty()){
            return new int[0];
        }
        int i=0;
        int[] f=new int[s.size()];
        while(!s.isEmpty()){
            int x=s.pop();
            f[i]=x;
            i++;
        }
        return f;
    }

    public boolean dfs(int current,int[][] prerequisites,boolean[] visited,boolean[] curr, Stack<Integer> s,  List<List<Integer>> graph){
        visited[current]=true;
        curr[current]=true;
        boolean temp=true;
        for(int neighbor:graph.get(current)){
            if(curr[neighbor]){
                return false;
            }
            if(!visited[neighbor] ){
            temp=dfs(neighbor,prerequisites,visited,curr,s,graph);
            if(temp==false){
                return false;
            }}
        }
        s.push(current);
        curr[current]=false;
        return true;
    }
}
