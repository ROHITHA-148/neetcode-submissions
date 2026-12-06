class Solution {
    public int countComponents(int n, int[][] edges) {
        int[] parent= new int[n];
        int[] rank=new int[n];
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            parent[i]=i;
            rank[i]=0;
        }
    for(int[] edge:edges){
         int a=edge[0];
         int b=edge[1];
         union(a,b,parent,rank);
       }
    for(int i=0;i<n;i++){
       set.add(find(i,parent));
    }
    return set.size();
    }

    public void union(int a, int b,int[] parent, int[] rank){
        int parA=find(a,parent);
        int parB=find(b,parent);
        if(rank[parA]==rank[parB]){
            parent[parB]=parA;
            rank[parA]++;
        }
        else if(rank[parA]>rank[parB]){
            parent[parB]=parA;
        }
        else{
            parent[parA]=parB;
        }
    }

    public int find(int x,int[] parent){
        if(parent[x]==x){
            return x;
        }
        return find(parent[x], parent);
    }
}
