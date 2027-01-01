class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] exp= {true,true,true};
        int[] res=new int[3];

        for(int i=0;i<triplets.length;i++){
            int count=0;
            for(int j=0;j<3;j++){
                if(target[j]>=triplets[i][j]){
                    count++;
                }
            }
            if(count==3){
                res[0]=Math.max(triplets[i][0],res[0]);
                res[1]=Math.max(triplets[i][1],res[1]);
                res[2]=Math.max(triplets[i][2],res[2]);
            }
        }
        for(int i=0;i<3;i++){
        if(target[i]!=res[i]){
                return false;
            }
        }
      
        return true;
    }
}
