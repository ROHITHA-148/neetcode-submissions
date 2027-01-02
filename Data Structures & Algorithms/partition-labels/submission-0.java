class Solution {
    public List<Integer> partitionLabels(String s) {
        char[] c=s.toCharArray();
        Map<Character,Integer> map=new HashMap<>();
        int low=0;
        List<Integer> result=new ArrayList<>();
        for(int i=0;i<c.length;i++){
            map.put(c[i],map.getOrDefault(c[i],0)+1);
        }
        for(int j=0;j<c.length;j++){
               boolean check=true;
            if(map.get(c[j])>0){
                map.put(c[j],map.get(c[j])-1);
            }
            for(int k=j;k>=low;k--){
            if(map.get(c[k])>0){
                check=false;
            }
            }
            if(check==true){
                result.add(j-low+1);
                low=j+1;

            }
        }
        return result;
    }
}
