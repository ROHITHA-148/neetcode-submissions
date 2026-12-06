class Solution {
    int[] result=new int[2];
    boolean check=true;
    public int[] findRedundantConnection(int[][] edges) {
        int[] parent=new int[edges.length+1];
        int[] rank=new int[edges.length+1];
        for(int i=0;i<edges.length+1;i++){
            parent[i]=i;
            rank[i]=0;
        }
        for(int[] edge:edges){
            int a= edge[0];
            int b=edge[1];
            union(a,b,parent,rank);
           if(!check){
            result[0]=a;
            result[1]=b;
            return new int[]{a,b};
           }
        }
       return result;
    }

    public void union(int a,int b,int[] parent, int[] rank){
        int parA=find(a,parent);
        int parB=find(b,parent);
        if(parA==parB){
           check=false;
        }
        else{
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
    }

    public int find(int a,int[] parent){
        if(parent[a]==a){
            return a;
        }
        return find(parent[a],parent);
    }
}
